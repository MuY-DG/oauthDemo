package com.muybaby.oauthdemo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * OAuth2 回调控制器
 * 将 /oauth/callback 的请求转发到 Spring Security 标准处理路径
 */
@Controller
public class OAuth2CallbackController {
    
    private static final Logger logger = LoggerFactory.getLogger(OAuth2CallbackController.class);

    @GetMapping("/oauth/callback")
    public String callback(HttpServletRequest request) {
        String code = request.getParameter("code");
        String state = request.getParameter("state");
        
        logger.info("=== OAuth2 回调 ===");
        logger.info("Code: {}", code);
        logger.info("State: {}", state);
        
        // 转发到 Spring Security 的标准 OAuth2 回调处理路径
        String forwardUrl = "/login/oauth2/code/linuxdo?" + request.getQueryString();
        logger.info("转发到: {}", forwardUrl);
        
        return "forward:" + forwardUrl;
    }
}
