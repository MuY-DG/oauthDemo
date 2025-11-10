<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/counter'

const authStore = useAuthStore()
const router = useRouter()
const loading = ref(false)

onMounted(async () => {
    if (!authStore.isAuthenticated) {
        // 未登录，重定向到首页
        router.push('/')
        return
    }

    // 刷新用户信息
    loading.value = true
    await authStore.checkAuth()
    loading.value = false
})
</script>

<template>
    <div class="user-page">
        <div v-if="loading" class="loading">
            <p>加载中...</p>
        </div>

        <div v-else-if="authStore.isAuthenticated && authStore.user" class="user-info">
            <div class="user-header">
                <div class="avatar">
                    <span class="avatar-text">{{ authStore.user.name?.charAt(0) || '?' }}</span>
                </div>
                <div class="user-basic">
                    <h1>{{ authStore.user.name }}</h1>
                    <p class="username">@{{ authStore.user.username }}</p>
                    <span class="user-id">ID: {{ authStore.user.id }}</span>
                </div>
            </div>

            <div class="info-cards">
                <div class="info-card">
                    <h3>📊 账户状态</h3>
                    <div class="info-item">
                        <span class="label">激活状态:</span>
                        <span :class="['badge', authStore.user.active ? 'badge-success' : 'badge-danger']">
                            {{ authStore.user.active ? '已激活' : '未激活' }}
                        </span>
                    </div>
                    <div class="info-item">
                        <span class="label">信任等级:</span>
                        <span class="value">{{ authStore.user.trust_level || 0 }}</span>
                    </div>
                    <div class="info-item">
                        <span class="label">禁言状态:</span>
                        <span :class="['badge', authStore.user.silenced ? 'badge-danger' : 'badge-success']">
                            {{ authStore.user.silenced ? '已禁言' : '正常' }}
                        </span>
                    </div>
                </div>

                <div class="info-card">
                    <h3>🔑 所有属性</h3>
                    <div class="json-view">
                        <pre>{{ JSON.stringify(authStore.user, null, 2) }}</pre>
                    </div>
                </div>
            </div>

            <div class="actions">
                <button @click="router.push('/')" class="btn btn-secondary">返回首页</button>
                <button @click="authStore.logout" class="btn btn-danger">退出登录</button>
            </div>
        </div>

        <div v-else class="not-authenticated">
            <h2>⚠️ 未登录</h2>
            <p>请先登录以查看个人信息</p>
            <button @click="router.push('/')" class="btn btn-primary">返回首页</button>
        </div>
    </div>
</template>

<style scoped>
.user-page {
    max-width: 900px;
    margin: 0 auto;
}

.loading {
    text-align: center;
    padding: 3rem;
    font-size: 1.2rem;
    color: #718096;
}

.user-info {
    background: white;
    border-radius: 12px;
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
    padding: 2rem;
}

.user-header {
    display: flex;
    align-items: center;
    gap: 2rem;
    padding-bottom: 2rem;
    border-bottom: 2px solid #e2e8f0;
    margin-bottom: 2rem;
}

.avatar {
    width: 100px;
    height: 100px;
    border-radius: 50%;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    display: flex;
    align-items: center;
    justify-content: center;
    flex-shrink: 0;
}

.avatar-text {
    font-size: 2.5rem;
    color: white;
    font-weight: bold;
}

.user-basic h1 {
    margin: 0 0 0.5rem 0;
    color: #2d3748;
    font-size: 1.8rem;
}

.username {
    color: #718096;
    font-size: 1.1rem;
    margin: 0.5rem 0;
}

.user-id {
    display: inline-block;
    background: #edf2f7;
    padding: 0.25rem 0.75rem;
    border-radius: 4px;
    font-size: 0.9rem;
    color: #4a5568;
}

.info-cards {
    display: grid;
    gap: 2rem;
    margin-bottom: 2rem;
}

.info-card {
    background: #f7fafc;
    padding: 1.5rem;
    border-radius: 8px;
    border: 1px solid #e2e8f0;
}

.info-card h3 {
    margin: 0 0 1rem 0;
    color: #2d3748;
}

.info-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 0.75rem 0;
    border-bottom: 1px solid #e2e8f0;
}

.info-item:last-child {
    border-bottom: none;
}

.label {
    font-weight: 500;
    color: #4a5568;
}

.value {
    color: #2d3748;
    font-weight: 600;
}

.badge {
    padding: 0.25rem 0.75rem;
    border-radius: 12px;
    font-size: 0.85rem;
    font-weight: 500;
}

.badge-success {
    background: #c6f6d5;
    color: #22543d;
}

.badge-danger {
    background: #fed7d7;
    color: #742a2a;
}

.json-view {
    background: #2d3748;
    padding: 1rem;
    border-radius: 6px;
    overflow-x: auto;
}

.json-view pre {
    margin: 0;
    color: #48bb78;
    font-size: 0.85rem;
    font-family: 'Courier New', monospace;
}

.actions {
    display: flex;
    gap: 1rem;
    justify-content: center;
}

.btn {
    padding: 0.75rem 2rem;
    border: none;
    border-radius: 6px;
    font-size: 1rem;
    cursor: pointer;
    transition: all 0.3s;
}

.btn-primary {
    background-color: #667eea;
    color: white;
}

.btn-primary:hover {
    background-color: #5a67d8;
}

.btn-secondary {
    background-color: #cbd5e0;
    color: #2d3748;
}

.btn-secondary:hover {
    background-color: #a0aec0;
}

.btn-danger {
    background-color: #f56565;
    color: white;
}

.btn-danger:hover {
    background-color: #e53e3e;
}

.not-authenticated {
    text-align: center;
    padding: 3rem;
    background: white;
    border-radius: 12px;
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
}

.not-authenticated h2 {
    color: #e53e3e;
    margin-bottom: 1rem;
}

@media (max-width: 768px) {
    .user-header {
        flex-direction: column;
        text-align: center;
    }

    .actions {
        flex-direction: column;
    }

    .btn {
        width: 100%;
    }
}
</style>
