package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingBillRecord;
import com.mashang.starmate.domain.vo.student.BillRecordDtlVo;
import com.mashang.starmate.domain.vo.student.BillRecordListVo;

public interface IBillRecordService extends IService<DrivingBillRecord> {

    double getLastMonthTotalIncome();
    double selectOnMonthTotalIncome();

    BillRecordListVo billRecordListVo();

    BillRecordDtlVo paymentDtl(Long payId);
}
