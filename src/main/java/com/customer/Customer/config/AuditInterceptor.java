package com.customer.Customer.config;

import com.customer.Customer.entity.Audit;
import com.customer.Customer.service.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;

@Component
public class AuditInterceptor implements HandlerInterceptor {

    private final AuditService auditService;


    public AuditInterceptor(AuditService auditService) {
        this.auditService = auditService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute("startTime", System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) {

        long startTime = (long) request.getAttribute("startTime");

        long endTime = System.currentTimeMillis();

        Audit audit = new Audit();

        audit.setCreatedAt(LocalDateTime.now());

        audit.setDevName("Customer API");

        audit.setApi_url(request.getRequestURI());

        audit.setHttp_method(request.getMethod());

        audit.setResponse(String.valueOf(response.getStatus()));

        audit.setTimeTaking(String.valueOf(endTime - startTime));

        auditService.create(audit);
    }
}
