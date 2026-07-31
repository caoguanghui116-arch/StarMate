package com.mashang.starmate.common.exception;

import com.mashang.starmate.Exception.BusinessException;
import com.mashang.starmate.common.constant.HttpStatus;
import com.mashang.starmate.common.vo.AjaxResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import java.util.stream.Collectors;

/**
 * 全局异常处理器——统一异常响应格式
 * <p>
 * 使用 {@link RestControllerAdvice} 拦截所有Controller层抛出的异常，
 * 将其转换为统一的 {@link AjaxResult} JSON格式返回给前端，
 * 避免异常直接暴露给用户或导致前端收到非JSON格式的错误页面。
 * </p>
 *
 * <h3>异常处理分层：</h3>
 * <ol>
 *   <li><b>AppointmentConflictException：</b>预约冲突（409），返回具体的冲突信息供前端展示</li>
 *   <li><b>BusinessException：</b>通用业务异常，消息直接返回给用户</li>
 *   <li><b>MethodArgumentNotValidException：</b>@Validated校验失败（RequestBody），汇总字段错误信息</li>
 *   <li><b>BindException：</b>参数绑定异常（Query参数校验），汇总字段错误信息</li>
 *   <li><b>RuntimeException：</b>运行时异常，记录详细堆栈，返回通用错误信息（隐藏内部细节）</li>
 *   <li><b>Exception：</b>兜底处理，捕获所有未处理的异常，记录堆栈，返回通用错误信息</li>
 * </ol>
 *
 * <h3>安全考虑：</h3>
 * <p>
 * RuntimeException和Exception的处理中，日志记录了完整的堆栈信息供运维排查，
 * 但返回给前端的只有"服务器内部错误"这一通用提示，不泄露任何内部实现细节。
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理预约冲突异常
     * <p>
     * 捕获 {@link AppointmentConflictException}，返回409状态码和冲突详情。
     * 日志级别为WARN，因为这是可预期的业务异常，非系统故障。
     * </p>
     *
     * @param e       预约冲突异常，包含教练姓名和冲突时间段
     * @param request HTTP请求对象，用于记录请求路径
     * @return AjaxResult，code=409，msg为冲突详情（如"教练 [张教练] 在 09:00 - 10:00 时段已被预约"）
     */
    @ExceptionHandler(AppointmentConflictException.class)
    public AjaxResult handleAppointmentConflict(AppointmentConflictException e, HttpServletRequest request) {
        log.warn("预约冲突 path={} msg={}", request.getRequestURI(), e.getMessage());
        return AjaxResult.error(e.getCode(), e.getMessage());
    }

    /**
     * 处理通用业务异常
     * <p>
     * 捕获所有 {@link BusinessException} 子类异常。
     * 如果异常有自定义错误码则使用，否则使用500（ERROR）。
     * </p>
     *
     * @param e       业务异常
     * @param request HTTP请求对象
     * @return AjaxResult，code为异常码或500，msg为异常消息
     */
    @ExceptionHandler(BusinessException.class)
    public AjaxResult handleBusinessException(BusinessException e, HttpServletRequest request) {
        log.warn("业务异常 path={} code={} msg={}", request.getRequestURI(), e.getCode(), e.getMessage());
        return AjaxResult.error(e.getCode() != 0 ? e.getCode() : HttpStatus.ERROR, e.getMessage());
    }

    /**
     * 处理@Validated校验异常（适用于@RequestBody参数）
     * <p>
     * 当请求体使用 {@code @Validated @RequestBody} 校验失败时触发。
     * 汇总所有字段校验错误信息，格式为："字段1: 错误1; 字段2: 错误2"。
     * </p>
     *
     * @param e       参数校验异常，包含BindingResult中的字段错误列表
     * @param request HTTP请求对象
     * @return AjaxResult，code=400（BAD_REQUEST），msg为汇总的校验错误信息
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public AjaxResult handleMethodArgumentNotValid(MethodArgumentNotValidException e,
                                                    HttpServletRequest request) {
        // 将所有字段错误信息拼接为分号分隔的字符串
        String msg = e.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));
        log.warn("参数校验失败 path={} errors={}", request.getRequestURI(), msg);
        return AjaxResult.error(HttpStatus.BAD_REQUEST, msg);
    }

    /**
     * 处理参数绑定异常（适用于@Validated Query参数）
     * <p>
     * 当GET请求的Query参数使用 {@code @Validated} 校验失败时触发。
     * </p>
     *
     * @param e       参数绑定异常
     * @param request HTTP请求对象
     * @return AjaxResult，code=400（BAD_REQUEST），msg为汇总的绑定错误信息
     */
    @ExceptionHandler(BindException.class)
    public AjaxResult handleBindException(BindException e, HttpServletRequest request) {
        String msg = e.getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));
        log.warn("参数绑定失败 path={} errors={}", request.getRequestURI(), msg);
        return AjaxResult.error(HttpStatus.BAD_REQUEST, msg);
    }

    /**
     * 处理运行时异常
     * <p>
     * 捕获所有 {@link RuntimeException}（包括NullPointerException、IllegalArgumentException等）。
     * 日志记录完整堆栈信息供排查，但向前端仅返回通用错误提示，避免泄露内部细节。
     * </p>
     *
     * @param e       运行时异常
     * @param request HTTP请求对象
     * @return AjaxResult，code=500，msg="服务器内部错误"
     */
    @ExceptionHandler(RuntimeException.class)
    public AjaxResult handleRuntimeException(RuntimeException e, HttpServletRequest request) {
        log.error("运行时异常 path={}", request.getRequestURI(), e);
        return AjaxResult.error("服务器内部错误");
    }

    /**
     * 兜底异常处理
     * <p>
     * 捕获所有未被上述处理器拦截的 {@link Exception}。
     * 作为最后一道防线，确保任何异常都能以统一的JSON格式返回，
     * 而不会出现Spring Boot默认的Whitelabel Error Page。
     * </p>
     *
     * @param e       未知异常
     * @param request HTTP请求对象
     * @return AjaxResult，code=500，msg="服务器内部错误"
     */
    @ExceptionHandler(Exception.class)
    public AjaxResult handleException(Exception e, HttpServletRequest request) {
        log.error("未知异常 path={}", request.getRequestURI(), e);
        return AjaxResult.error("服务器内部错误");
    }
}
