package com.muybaby.oauthdemo.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * OAuth REST API 控制器
 * 前后端分离架构，提供纯 JSON API
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "${frontend.url}", allowCredentials = "true")
public class OAuthController {

    private static final Logger logger = LoggerFactory.getLogger(OAuthController.class);

    @Value("${frontend.url}")
    private String frontendUrl;

    /**
     * 获取用户信息 API
     */
    @GetMapping("/user")
    public Map<String, Object> getUserInfo(@AuthenticationPrincipal OAuth2User principal) {
        logger.info("=== API: 获取用户信息 ===");
        
        Map<String, Object> response = new HashMap<>();
        
        if (principal != null) {
            logger.info("用户已认证: {}", principal.getName());
            logger.info("用户属性: {}", principal.getAttributes());
            
            response.put("authenticated", true);
            response.put("user", principal.getAttributes());
        } else {
            logger.warn("用户未认证");
            response.put("authenticated", false);
            response.put("user", null);
        }
        
        return response;
    }

    /**
     * 检查认证状态
     */
    @GetMapping("/auth/status")
    public Map<String, Object> getAuthStatus(@AuthenticationPrincipal OAuth2User principal) {
        logger.info("=== API: 检查认证状态 ===");
        
        Map<String, Object> response = new HashMap<>();
        response.put("authenticated", principal != null);
        
        if (principal != null) {
            response.put("userId", principal.getAttribute("id"));
            response.put("username", principal.getAttribute("username"));
            response.put("name", principal.getAttribute("name"));
        }
        
        return response;
    }

    /**
     * 登出接口
     */
    @PostMapping("/auth/logout")
    public Map<String, Object> logout(HttpServletResponse response) throws IOException {
        logger.info("=== API: 用户登出 ===");
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "已成功登出");
        
        return result;
    }
}
