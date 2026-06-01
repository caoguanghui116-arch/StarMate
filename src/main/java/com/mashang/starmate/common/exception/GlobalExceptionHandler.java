package com.mashang.starmate.common.exception;

import com.mashang.starmate.Exception.BusinessException;
import com.mashang.starmate.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.AjaxResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import java.util.stream.Collectors;

/**
 * 全局异常处理器——统一异常响应格式
 *
 * @author StarMate
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 预约冲突异常
     */
    @ExceptionHandler(AppointmentConflictException.class)
    public AjaxResult handleAppointmentConflict(AppointmentConflictException e, HttpServletRequest request) {
        log.warn("预约冲突 path={} msg={}", request.getRequestURI(), e.getMessage());
        return AjaxResult.error(e.getCode(), e.getMessage());
    }

    /**
     * 业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public AjaxResult handleBusinessException(BusinessException e, HttpServletRequest request) {
        log.warn("业务异常 path={} code={} msg={}", request.getRequestURI(), e.getCode(), e.getMessage());
        return AjaxResult.error(e.getCode() != 0 ? e.getCode() : HttpStatus.ERROR, e.getMessage());
    }

    /**
     * 参数校验异常（@Validated on RequestBody）
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public AjaxResult handleMethodArgumentNotValid(MethodArgumentNotValidException e,
                                                    HttpServletRequest request) {
        String msg = e.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));
        log.warn("参数校验失败 path={} errors={}", request.getRequestURI(), msg);
        return AjaxResult.error(HttpStatus.BAD_REQUEST, msg);
    }

    /**
     * 参数绑定异常（@Validated on query params）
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
     * 运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public AjaxResult handleRuntimeException(RuntimeException e, HttpServletRequest request) {
        log.error("运行时异常 path={}", request.getRequestURI(), e);
        return AjaxResult.error("服务器内部错误");
    }

    /**
     * 兜底异常
     */
    @ExceptionHandler(Exception.class)
    public AjaxResult handleException(Exception e, HttpServletRequest request) {
        log.error("未知异常 path={}", request.getRequestURI(), e);
        return AjaxResult.error("服务器内部错误");
    }
}
