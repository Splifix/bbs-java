package com.bbs.advice;

import cn.hutool.json.JSONUtil;
import com.bbs.base.ApiResponse;
import com.bbs.enums.ErrorEnum;
import com.bbs.exception.AssertException;
import com.bbs.exception.FeignBusinessException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.io.IOException;
import java.util.stream.Collectors;

@ControllerAdvice
@Slf4j
public class GlobalControllerAdvice {
    // 全局异常处理
    @ResponseBody
    @ExceptionHandler(value = Exception.class)
    public ApiResponse<String> defaultException(Exception e) {
        String msg = "系统内部出错";
        log.error(msg, e);
        return ApiResponse.error(msg);
    }
    @ResponseBody
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Void> handleValidationException(MethodArgumentNotValidException ex) {
        return ApiResponse.error(ErrorEnum.PARAM_ERROR) ;
    }

    @ResponseBody
    @ExceptionHandler(value = AssertException.class)
    public ApiResponse<Void> assertException(AssertException e){
        return ApiResponse.error(e.getCode(),e.getMsg()) ;
    }



}
