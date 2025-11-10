package com.muybaby.oauthdemo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;

/**
 * 自定义 OAuth2 用户服务
 * 处理 Linux.do 的用户信息响应
 */
@Service
public class LinuxDoOAuth2UserService extends DefaultOAuth2UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(LinuxDoOAuth2UserService.class);

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        logger.info("=== 开始加载 OAuth2 用户信息 ===");
        
        try {
            // 调用父类方法获取用户信息
            OAuth2User oauth2User = super.loadUser(userRequest);
            
            logger.info("成功获取用户信息");
            logger.info("用户属性: {}", oauth2User.getAttributes());
            
            Map<String, Object> attributes = oauth2User.getAttributes();
            
            // 确保有 id 字段
            if (!attributes.containsKey("id")) {
                logger.error("用户信息中缺少 'id' 字段！");
                throw new OAuth2AuthenticationException("用户信息中缺少必需的 'id' 字段");
            }
            
            // 创建新的 OAuth2User，使用 "id" 作为 nameAttributeKey
            return new DefaultOAuth2User(
                Collections.singleton(() -> "ROLE_USER"),
                attributes,
                "id"
            );
            
        } catch (Exception e) {
            logger.error("加载用户信息失败", e);
            throw new OAuth2AuthenticationException("加载用户信息失败: " + e.getMessage());
        }
    }
}
