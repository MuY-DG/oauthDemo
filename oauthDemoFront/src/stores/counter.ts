import { ref, computed } from 'vue'
import { defineStore } from 'pinia'
import { authApi, type UserInfo } from '@/api/auth'

export const useAuthStore = defineStore('auth', () => {
  // 状态
  const user = ref<UserInfo | null>(null)
  const isAuthenticated = ref(false)
  const isLoading = ref(false)

  // 计算属性
  const username = computed(() => user.value?.username || '')
  const displayName = computed(() => user.value?.name || user.value?.username || '游客')

  /**
   * 检查认证状态
   */
  async function checkAuth() {
    isLoading.value = true
    try {
      const status = await authApi.checkAuthStatus()
      isAuthenticated.value = status.authenticated

      if (status.authenticated) {
        // 获取完整用户信息
        const userInfo = await authApi.getUserInfo()
        user.value = userInfo.user
      } else {
        user.value = null
      }
    } catch (error) {
      console.error('检查认证状态失败:', error)
      isAuthenticated.value = false
      user.value = null
    } finally {
      isLoading.value = false
    }
  }

  /**
   * 登录 - 跳转到 OAuth2 授权页面
   */
  function login() {
    const loginUrl = authApi.getLoginUrl()
    console.log('跳转到登录页面:', loginUrl)
    window.location.href = loginUrl
  }

  /**
   * 登出
   */
  async function logout() {
    try {
      await authApi.logout()
      user.value = null
      isAuthenticated.value = false
      console.log('登出成功')
    } catch (error) {
      console.error('登出失败:', error)
    }
  }

  return {
    // 状态
    user,
    isAuthenticated,
    isLoading,
    // 计算属性
    username,
    displayName,
    // 方法
    checkAuth,
    login,
    logout
  }
})
