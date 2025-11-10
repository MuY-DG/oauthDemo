<script setup lang="ts">
import { useAuthStore } from '@/stores/counter'

const authStore = useAuthStore()
</script>

<template>
  <div class="home">
    <div class="hero">
      <h1>🎉 欢迎来到 Linux.do OAuth Demo</h1>
      <p class="subtitle">这是一个前后端分离的 OAuth2 认证示例项目</p>

      <div class="features">
        <div class="feature-card">
          <h3>🔐 OAuth2 认证</h3>
          <p>集成 Linux.do 论坛 OAuth2 登录</p>
        </div>
        <div class="feature-card">
          <h3>🚀 前后端分离</h3>
          <p>Vue 3 + Spring Boot 架构</p>
        </div>
        <div class="feature-card">
          <h3>📱 响应式设计</h3>
          <p>支持桌面和移动端访问</p>
        </div>
      </div>

      <div class="auth-status">
        <template v-if="authStore.isAuthenticated">
          <div class="status-card authenticated">
            <h2>✅ 您已登录</h2>
            <p>欢迎回来，<strong>{{ authStore.displayName }}</strong>！</p>
            <router-link to="/user" class="btn btn-primary">查看个人信息</router-link>
          </div>
        </template>
        <template v-else>
          <div class="status-card unauthenticated">
            <h2>👋 您好，游客</h2>
            <p>使用 Linux.do 账号登录以体验完整功能</p>
            <button @click="authStore.login" class="btn btn-primary">
              <span>🔑 使用 Linux.do 登录</span>
            </button>
          </div>
        </template>
      </div>
    </div>

    <div class="info-section">
      <h2>技术栈</h2>
      <div class="tech-stack">
        <div class="tech-item">
          <strong>前端：</strong> Vue 3 + TypeScript + Vite + Pinia
        </div>
        <div class="tech-item">
          <strong>后端：</strong> Spring Boot 3 + Spring Security OAuth2 Client
        </div>
        <div class="tech-item">
          <strong>认证：</strong> OAuth 2.0 授权码模式
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.home {
  padding: 2rem 0;
}

.hero {
  text-align: center;
  margin-bottom: 3rem;
}

.hero h1 {
  font-size: 2.5rem;
  color: #2d3748;
  margin-bottom: 1rem;
}

.subtitle {
  font-size: 1.2rem;
  color: #718096;
  margin-bottom: 3rem;
}

.features {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 2rem;
  margin-bottom: 3rem;
}

.feature-card {
  background: white;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s;
}

.feature-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.feature-card h3 {
  color: #667eea;
  margin-bottom: 0.5rem;
}

.auth-status {
  margin: 3rem 0;
}

.status-card {
  max-width: 500px;
  margin: 0 auto;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
}

.status-card.authenticated {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.status-card.unauthenticated {
  background: white;
}

.status-card h2 {
  margin-bottom: 1rem;
}

.btn {
  display: inline-block;
  padding: 0.75rem 2rem;
  border: none;
  border-radius: 6px;
  font-size: 1rem;
  cursor: pointer;
  transition: all 0.3s;
  text-decoration: none;
  margin-top: 1rem;
}

.btn-primary {
  background-color: #48bb78;
  color: white;
}

.btn-primary:hover {
  background-color: #38a169;
  transform: scale(1.05);
}

.status-card.authenticated .btn-primary {
  background-color: white;
  color: #667eea;
}

.status-card.authenticated .btn-primary:hover {
  background-color: #f7fafc;
}

.info-section {
  background: white;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.info-section h2 {
  text-align: center;
  color: #2d3748;
  margin-bottom: 1.5rem;
}

.tech-stack {
  display: grid;
  gap: 1rem;
}

.tech-item {
  padding: 1rem;
  background: #f7fafc;
  border-left: 4px solid #667eea;
  border-radius: 4px;
}

.tech-item strong {
  color: #667eea;
}
</style>
