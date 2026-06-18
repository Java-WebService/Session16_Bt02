package com.re.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

import static org.springframework.security.core.context.SecurityContextHolder.getContext;

@Slf4j
@Aspect
@Component
public class AuditLogAspect {

    @After("execution(* com.re.controller.EmployeeController.getEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();

        String username = "Anonymous";
        if (getContext().getAuthentication() != null) {
            username = getContext().getAuthentication().getName();
        }

        LocalDateTime now = LocalDateTime.now();

        log.info("[AUDIT LOG] Tài khoản '{}' đã gọi hàm '{}' vào lúc {}", username, methodName, now);
    }
}
