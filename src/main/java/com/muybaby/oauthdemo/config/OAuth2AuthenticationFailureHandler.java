package com.muybaby.oauthdemo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * OAuth2 认证失败处理器
 * 记录详细的错误日志
 */
@Configuration
public class OAuth2AuthenticationFailureHandler implements AuthenticationFailureHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(OAuth2AuthenticationFailureHandler.class);

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, 
                                       HttpServletResponse response,
                                       AuthenticationException exception) throws IOException, ServletException {
        
        logger.error("OAuth2 认证失败！");
        logger.error("错误类型: {}", exception.getClass().getName());
        logger.error("错误信息: {}", exception.getMessage());
        logger.error("详细堆栈:", exception);
        
        // 记录请求信息
        logger.error("请求 URI: {}", request.getRequestURI());
        logger.error("请求参数: code={}, state={}", 
            request.getParameter("code"), 
            request.getParameter("state"));
        
        // 重定向到登录页面并显示错误
        response.sendRedirect("/login?error");
    }
}
