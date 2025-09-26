package com.bbs.aop;

import cn.hutool.json.JSONUtil;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

@Aspect
@Component
@Slf4j
public class ControllerLogAspect {

    @Pointcut("execution(public * com.bbs.controller..*.*(..))")
    public void controllerMethods() {
    }

    @Around("controllerMethods()")
    public Object logController(ProceedingJoinPoint joinPoint) throws Throwable {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return joinPoint.proceed();
        }

        HttpServletRequest request = attributes.getRequest();

        // 请求信息
        String url = request.getRequestURL().toString();
        String method = request.getMethod();
        String classMethod = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();
        String params = getParams(request, args);

        long start = System.currentTimeMillis();

        // 👉 请求前日志
        log.info("[请求开始] {} {} -> {} | params: {}", method, url, classMethod, params);

        Object result = null;
        Throwable ex = null;
        try {
            result = joinPoint.proceed();
            return result;
        } catch (Throwable throwable) {
            ex = throwable;
            throw throwable;
        } finally {
            long duration = System.currentTimeMillis() - start;

            // 👉 请求后日志
            if (ex != null) {
                log.error("[请求异常] {} | cost: {}ms", classMethod, duration, ex);
            } else {
                log.info("[请求结束] {} | cost: {}ms | response: {}", classMethod, duration, toJson(result));
            }
        }
    }

    private String getParams(HttpServletRequest request, Object[] args) {
        if ("GET".equalsIgnoreCase(request.getMethod())) {
            return request.getQueryString();
        }
        StringBuilder sb = new StringBuilder();
        for (Object arg : args) {
            if (arg instanceof ServletRequest || arg instanceof ServletResponse || arg instanceof MultipartFile) {
                continue;
            }
            try {
                sb.append(toJson(arg)).append(" ");
            } catch (Exception ignored) {}
        }
        return sb.toString().trim();
    }


    private String toJson(Object obj) {
        try {
            return JSONUtil.toJsonStr(obj);
        } catch (Exception e) {
            return String.valueOf(obj);
        }
    }
}
