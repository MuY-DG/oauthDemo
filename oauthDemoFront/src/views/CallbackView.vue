<script setup lang="ts">
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/counter'

const router = useRouter()
const authStore = useAuthStore()

onMounted(async () => {
    console.log('OAuth 回调页面加载')

    // 等待一下让后端 Session 生效
    await new Promise((resolve) => setTimeout(resolve, 500))

    // 检查认证状态
    await authStore.checkAuth()

    if (authStore.isAuthenticated) {
        console.log('认证成功，跳转到用户信息页')
        router.push('/user')
    } else {
        console.error('认证失败，返回首页')
        router.push('/')
    }
})
</script>

<template>
    <div class="callback-page">
        <div class="loading-container">
            <div class="spinner"></div>
            <h2>正在处理登录...</h2>
            <p>请稍候，即将跳转</p>
        </div>
    </div>
</template>

<style scoped>
.callback-page {
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 60vh;
}

.loading-container {
    text-align: center;
    padding: 3rem;
    background: white;
    border-radius: 12px;
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
}

.spinner {
    width: 50px;
    height: 50px;
    margin: 0 auto 1.5rem;
    border: 4px solid #e2e8f0;
    border-top-color: #667eea;
    border-radius: 50%;
    animation: spin 1s linear infinite;
}

@keyframes spin {
    to {
        transform: rotate(360deg);
    }
}

h2 {
    color: #2d3748;
    margin-bottom: 0.5rem;
}

p {
    color: #718096;
}
</style>
