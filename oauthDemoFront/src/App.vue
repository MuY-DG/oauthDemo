<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router'
import { onMounted } from 'vue'
import { useAuthStore } from '@/stores/counter'

const authStore = useAuthStore()

// 页面加载时检查认证状态
onMounted(() => {
  authStore.checkAuth()
})
</script>

<template>
  <div id="app">
    <header>
      <div class="header-container">
        <div class="logo-section">
          <h1>Linux.do OAuth Demo</h1>
        </div>

        <nav>
          <RouterLink to="/">首页</RouterLink>
          <RouterLink to="/user" v-if="authStore.isAuthenticated">用户信息</RouterLink>

          <div class="auth-section">
            <span v-if="authStore.isLoading" class="loading">加载中...</span>
            <template v-else-if="authStore.isAuthenticated">
              <span class="username">{{ authStore.displayName }}</span>
              <button @click="authStore.logout" class="btn btn-logout">登出</button>
            </template>
            <button v-else @click="authStore.login" class="btn btn-login">登录</button>
          </div>
        </nav>
      </div>
    </header>

    <main>
      <RouterView />
    </main>

    <footer>
      <p>Linux.do OAuth2 认证 Demo - 前后端分离版本</p>
    </footer>
  </div>
</template>

<style scoped>
#app {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 1rem 2rem;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.header-container {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
}

.logo-section h1 {
  margin: 0;
  font-size: 1.5rem;
}

nav {
  display: flex;
  align-items: center;
  gap: 1.5rem;
}

nav a {
  color: white;
  text-decoration: none;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  transition: background-color 0.3s;
}

nav a:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

nav a.router-link-exact-active {
  background-color: rgba(255, 255, 255, 0.2);
  font-weight: bold;
}

.auth-section {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.username {
  font-weight: 500;
}

.loading {
  color: rgba(255, 255, 255, 0.8);
  font-style: italic;
}

.btn {
  padding: 0.5rem 1.5rem;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 0.9rem;
  transition: all 0.3s;
}

.btn-login {
  background-color: #48bb78;
  color: white;
}

.btn-login:hover {
  background-color: #38a169;
}

.btn-logout {
  background-color: #f56565;
  color: white;
}

.btn-logout:hover {
  background-color: #e53e3e;
}

main {
  flex: 1;
  max-width: 1200px;
  margin: 2rem auto;
  padding: 0 2rem;
  width: 100%;
}

footer {
  background-color: #f7fafc;
  text-align: center;
  padding: 1rem;
  color: #718096;
  border-top: 1px solid #e2e8f0;
}

@media (max-width: 768px) {
  .header-container {
    flex-direction: column;
    gap: 1rem;
  }

  nav {
    width: 100%;
    justify-content: center;
  }
}
</style>
