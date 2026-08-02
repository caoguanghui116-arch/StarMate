
package com.mashang.starmate.controller.student;

import com.alipay.api.AlipayApiException;
import com.alipay.api.internal.util.AlipaySignature;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.domain.entity.DrivingBillRecord;
import com.mashang.starmate.domain.entity.DrivingChargeLtem;
import com.mashang.starmate.domain.entity.DrivingPay;
import com.mashang.starmate.domain.param.manager.query.PayRequest;
import com.mashang.starmate.domain.vo.student.BillRecordDtlVo;
import com.mashang.starmate.domain.vo.student.BillRecordListVo;
import com.mashang.starmate.handler.AlipayUtils;
import com.mashang.starmate.service.manager.IBillRecordService;
import com.mashang.starmate.service.manager.IDrivingBillRecordService;
import com.mashang.starmate.service.student.IDrivingChargeLtemService;
import com.mashang.starmate.service.student.IPayService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.utils.SecurityUtils;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 学员端--财务管理控制器
 * <p>
 * 负责学员端的缴费支付和账单查询功能，包括：
 * 1. 支付宝支付发起（支持固定收费项目和自定义金额两种模式）
 * 2. 支付宝异步回调通知处理（验签、更新支付状态、生成账单记录）
 * 3. 缴费记录列表查询
 * 4. 缴费详情查询
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "学员端--财务管理")
@RestController
@RequestMapping("/financial/management")
public class FinancialManagementController extends BaseController {

    /**
     * 收费项目服务（查询和管理预设收费项目）
     */
    @Autowired
    private IDrivingChargeLtemService chargeLtemService;

    /**
     * 支付服务（支付记录的保存和查询）
     */
    @Autowired
    private IPayService payService;

    /**
     * 支付宝工具类（生成支付表单）
     */
    @Autowired
    private AlipayUtils alipayUtils;

    /**
     * 账单记录服务（账单的保存）
     */
    @Autowired
    private IDrivingBillRecordService billRecordService;

    /**
     * 账单记录服务实现（学员端账单查询）
     */
    @Autowired
    private IBillRecordService billRecordServiceImpl;

    /**
     * 发起支付宝支付
     * <p>
     * 接口路径: POST /financial/management/pay（produces text/html，直接输出HTML表单自动提交）
     * 请求参数: req - 支付请求参数
     *   - 固定收费模式: chargeItemId不为null，使用预设收费项目
     *   - 自定义收费模式: chargeItemId为null，使用chargeItemName和amount自定义
     * 返回值: String HTML支付表单（自动POST到支付宝）
     * 业务逻辑:
     *   1. 判断chargeItemId是否存在，区分固定和自定义收费模式
     *   2. 生成支付记录（payNo = "PAY" + 时间戳）
     *   3. 调用支付宝工具生成支付表单HTML
     * </p>
     */
    @PostMapping(value = "/pay", produces = "text/html")
    @Operation(summary = "支付接口")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    public String pay(@RequestBody PayRequest req)
            throws AlipayApiException {
        Long chargeItemId;
        String subject;
        double amount;

        // ================== 1. 固定收费项目 ==================
        if (req.getChargeItemId() != null) {
            DrivingChargeLtem item =
                    chargeLtemService.getById(req.getChargeItemId());
            if (item == null) {
                throw new RuntimeException("收费项目不存在");
            }
            chargeItemId = item.getChargeLtemId();
            subject = item.getChargeLtemName();
            amount = item.getAmount();
        }
        // ================== 2. 自定义收费项目 ==================
        else {
            if (req.getAmount() == null || req.getAmount() <= 0) {
                throw new RuntimeException("自定义金额非法");
            }
            // 新增一个收费项目（保留记录）
            DrivingChargeLtem customItem = new DrivingChargeLtem();
            customItem.setChargeLtemName(req.getChargeItemName());
            customItem.setAmount(req.getAmount());
            customItem.setDelFlag("0");
            chargeLtemService.save(customItem);
            chargeItemId = customItem.getChargeLtemId();
            subject = customItem.getChargeLtemName();
            amount = customItem.getAmount();
        }

        // ================== 3. 生成支付记录 ==================
        DrivingPay pay = new DrivingPay();
        pay.setUserId(SecurityUtils.getUserId());
        pay.setChargeLtemId(chargeItemId);
        pay.setDetailedExplanation(req.getDetailedExplanation());
        pay.setPayType("1");                               // 支付类型: 支付宝
        pay.setCreateTime(new Date());
        pay.setDelFlag("0");
        pay.setStatus("0");                                // 初始状态: 待支付
        String payNo = "PAY" + System.currentTimeMillis(); // 生成唯一支付单号
        pay.setPayNo(payNo);
        payService.save(pay);

        // ================== 4. 调用支付宝生成支付表单HTML ==================
        return alipayUtils.createPayForm(payNo, String.valueOf(amount), subject);
    }

    /**
     * 支付宝异步回调通知接口
     * <p>
     * 接口路径: POST /financial/management/notify
     * 请求参数: request - 支付宝POST的原始请求（含签名、交易号等参数）
     * 返回值: String "success"表示处理成功，"fail"表示处理失败
     * 业务逻辑:
     *   1. 获取支付宝回调的所有参数
     *   2. 使用支付宝公钥进行RSA2验签
     *   3. 验签通过后，根据out_trade_no查询支付记录
     *   4. 生成对应的账单记录（入账）
     *   5. 返回success/fail告知支付宝是否重试
     * </p>
     */
    @PostMapping("/notify")
    public String notify(HttpServletRequest request) throws Exception {
        // 1. 获取支付宝回调参数
        Map<String, String> params = new HashMap<>();
        Map<String, String[]> requestParams = request.getParameterMap();
        for (String name : requestParams.keySet()) {
            String[] values = requestParams.get(name);
            String valueStr = String.join(",", values);
            params.put(name, valueStr);
        }

        // 打印参数，用于调试
        System.out.println("支付宝回调参数: " + params);
        if (params.isEmpty()) {
            return "fail"; // 没收到参数，直接返回失败
        }

        // 2. RSA2签名验证
        boolean signVerified = AlipaySignature.rsaCheckV1(
                params,
                // 支付宝公钥（RSA2验签）
                "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAovxBFYEbZmihGx3erIh9C4IIS4wdspvd+oMuHAvoTGAwHUPlH/vGpkv2JCMiv7MoaQ+PkPjz9TefGVYmR0Ud/o/jVx113m6YU4++uJd8TWe+Zs4BZV5UO048FGrEZQn4RIdWh3QO0AqTY/vJ09JQMZqfk8Zm988rZw52Wvoz6JGoz7wlAc0LTPe3PfHg5r4w5Cx7oSrxSshUeIh7aT/Hq3ElrgKolqdGpIZC7XJoNEWtrSZ194J1DLzSTsdzpSX1Mz3c0EInJkzAngM/Oausz+FE1TeJMNZGkbEttjmUKEFow8G9bc31KbmVWnZtHiRHyd8IioRgRCXrVo+pXACRFQIDAQAB",
                "utf-8",
                "RSA2"
        );

        if (!signVerified) {
            System.out.println("验签失败");
            return "fail";
        }

        // 3. 业务处理：根据支付单号查询支付记录
        String payNo = params.get("out_trade_no");
        DrivingPay pay = payService.getOne(
                new LambdaQueryWrapper<DrivingPay>().eq(DrivingPay::getPayNo, payNo)
        );
        if (pay == null) {
            return "fail";
        }

        // 4. 生成账单记录（入账）
        DrivingBillRecord record = new DrivingBillRecord();
        record.setPayId(pay.getPayId());
        record.setUserId(pay.getUserId());
        record.setChargeLtemId(pay.getChargeLtemId());
        record.setCreateTime(new Date());
        record.setDelFlag("0");
        billRecordService.save(record);

        return "success";
    }

    /**
     * 查询学员缴费记录列表
     * <p>
     * 接口路径: GET /financial/management/payment/record
     * 返回值: R 包含当前登录学员的缴费记录列表
     * 业务逻辑: 根据当前登录用户ID查询所有缴费账单
     * </p>
     */
    @Operation(summary = "缴费记录")
    @GetMapping("/payment/record")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    public R<BillRecordListVo> paymentRecord() {
        return R.ok(billRecordServiceImpl.billRecordListVo());
    }

    /**
     * 查询缴费详情
     * <p>
     * 接口路径: GET /financial/management/payment/{payId}
     * 路径参数: payId - 支付记录ID
     * 返回值: R 包含缴费详情VO（支付金额、时间、收费项目等）
     * </p>
     */
    @Operation(summary = "缴费详情")
    @GetMapping("/payment/{payId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    @Parameter(name = "payId", description = "支付id")
    public R<BillRecordDtlVo> paymentDtl(@PathVariable Long payId) {
        return R.ok(billRecordServiceImpl.paymentDtl(payId));
    }

}
