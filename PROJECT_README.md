# Linux.do OAuth Demo - 前后端分离版本

完整的前后端分离 OAuth2 认证项目，集成 Linux.do 论坛登录。

## 🚀 快速开始

### 1. 启动后端
```bash
cd oauthDemo
./mvnw spring-boot:run
# 运行在 http://localhost:8080
```

### 2. 启动前端
```bash
cd oauthDemoFront
npm install
npm run dev
# 运行在 http://localhost:5173
```

### 3. 访问应用
打开浏览器访问 `http://localhost:5173`

## 📖 技术栈

**后端**: Spring Boot 3 + Spring Security OAuth2 Client  
**前端**: Vue 3 + TypeScript + Vite + Pinia + Axios

## 🔄 OAuth2 流程

```
用户点击登录 
  → 跳转 Linux.do 授权页 
  → 授权后回调后端 
  → 后端创建 Session 
  → 重定向前端 
  → 前端获取用户信息
```

## 📋 API 端点

- `GET /oauth2/authorization/linuxdo` - OAuth2 授权入口
- `GET /api/auth/status` - 检查登录状态
- `GET /api/user` - 获取用户信息（需登录）
- `POST /api/auth/logout` - 退出登录

## ⚙️ 配置

### 后端 (`application.properties`)
```properties
frontend.url=http://localhost:5173
spring.security.oauth2.client.registration.linuxdo.client-id=你的ID
spring.security.oauth2.client.registration.linuxdo.client-secret=你的密钥
```

### 前端 (`src/api/client.ts`)
```typescript
baseURL: 'http://localhost:8080/api',
withCredentials: true  // 必须！
```

## 🎯 关键特性

✅ 完整的 OAuth2 授权码流程  
✅ CORS 跨域支持  
✅ Session 会话管理  
✅ 响应式 UI 设计  
✅ TypeScript 类型安全  
✅ 详细错误日志

## 📝 项目结构

```
├── oauthDemo/                 # 后端 Spring Boot
│   └── src/main/java/...
│       ├── config/           # Security 配置
│       └── controller/       # REST API
└── oauthDemoFront/           # 前端 Vue 3
    └── src/
        ├── api/              # API 调用
        ├── stores/           # 状态管理
        ├── views/            # 页面组件
        └── router/           # 路由配置
```

## 🔧 开发提示

1. **Cookie 跨域**：必须设置 `withCredentials: true`
2. **CORS 配置**：后端允许前端域名 + `allowCredentials: true`
3. **回调地址**：Linux.do 后台配置为 `http://localhost:8080/oauth/callback`

查看完整文档请访问 `oauthDemoFront/README.md`
