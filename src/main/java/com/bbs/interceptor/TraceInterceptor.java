package com.bbs.interceptor;

import com.bbs.constants.MDCConstants;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.slf4j.MDC;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Slf4j
public class TraceInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler) throws Exception {
        // Generate a unique traceId for each request
        String traceId = UUID.randomUUID().toString();

        // Store the traceId in MDC (Mapped Diagnostic Context) for logging
        MDC.put(MDCConstants.TRACE_ID, traceId);

        return true;
    }

    @Override
    public void postHandle(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler, ModelAndView modelAndView) throws Exception {
        // This method is executed after the controller method is invoked but before the view is rendered
    }

    @Override
    public void afterCompletion(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler, Exception ex) throws Exception {
        // Clean up MDC after request completion
        MDC.remove(MDCConstants.TRACE_ID);
    }
}
