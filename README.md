# Linux.do OAuth2 Demo

这是一个使用 Spring Boot 和 Spring Security OAuth2 实现的 Linux.do 论坛 OAuth 登录示例应用。

## 功能特性

- ✅ OAuth2 授权码流程登录
- ✅ 获取用户信息
- ✅ 安全的会话管理
- ✅ 美观的用户界面

## 技术栈

- Spring Boot 3.5.7
- Spring Security OAuth2 Client
- Thymeleaf 模板引擎
- Java 17

## OAuth2 配置信息

- **Client ID**: g2yTiodtlRdmCknbSIwkmUaInH2VeyRw
- **Client Secret**: 0HlAwoIrPRfclOsSkjYuqV2fsLPdzEF4
- **应用名**: MuYbaby
- **应用主页**: http://muybaby.muybaby.icu
- **回调地址**: http://muybaby.muybaby.icu/oauth/callback

## Linux.do OAuth2 端点

- **授权端点**: https://connect.linux.do/oauth2/authorize
- **令牌端点**: https://connect.linux.do/oauth2/token
- **用户信息端点**: https://connect.linux.do/oauth2/userinfo

## 快速开始

### 1. 构建项目

```bash
mvn clean install
```

### 2. 运行应用

```bash
mvn spring-boot:run
```

或者运行打包后的 jar:

```bash
java -jar target/oauthDemo-0.0.1-SNAPSHOT.jar
```

### 3. 访问应用

打开浏览器访问:
- 本地开发: http://localhost:8080
- 生产环境: http://muybaby.muybaby.icu

## 页面说明

- **首页** (`/`): 欢迎页面,提供登录入口
- **登录页** (`/login`): OAuth2 登录页面
- **用户信息页** (`/user`): 显示登录用户的详细信息
- **API 接口** (`/api/user`): 以 JSON 格式返回用户信息

## OAuth2 流程

1. 用户点击"使用 Linux.do 登录"按钮
2. 应用重定向到 Linux.do 授权页面
3. 用户在 Linux.do 上授权
4. Linux.do 重定向回应用的回调地址,携带授权码
5. 应用使用授权码换取访问令牌
6. 应用使用访问令牌获取用户信息
7. 用户成功登录,显示用户信息页面

## 配置说明

所有 OAuth2 配置都在 `src/main/resources/application.properties` 中:

```properties
# OAuth2 客户端注册
spring.security.oauth2.client.registration.linuxdo.client-id=your-client-id
spring.security.oauth2.client.registration.linuxdo.client-secret=your-client-secret
spring.security.oauth2.client.registration.linuxdo.redirect-uri=http://muybaby.muybaby.icu/oauth/callback

# OAuth2 提供商配置
spring.security.oauth2.client.provider.linuxdo.authorization-uri=https://connect.linux.do/oauth2/authorize
spring.security.oauth2.client.provider.linuxdo.token-uri=https://connect.linux.do/oauth2/token
spring.security.oauth2.client.provider.linuxdo.user-info-uri=https://connect.linux.do/oauth2/userinfo
```

## 安全配置

应用使用 Spring Security 保护端点:
- `/`, `/login`, `/error` - 公开访问
- 其他所有端点 - 需要认证

## 开发说明

### 项目结构

```
src/main/java/com/muybaby/oauthdemo/
├── OauthDemoApplication.java          # 主应用类
├── config/
│   └── SecurityConfig.java            # Spring Security 配置
└── controller/
    └── OAuthController.java           # OAuth 控制器

src/main/resources/
├── application.properties             # 应用配置
└── templates/                         # Thymeleaf 模板
    ├── index.html                     # 首页
    ├── login.html                     # 登录页
    └── user.html                      # 用户信息页
```

## 许可证

本项目仅用于学习和测试目的。

## 作者

MuYbaby
