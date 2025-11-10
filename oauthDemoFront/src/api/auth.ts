import apiClient from './client'

export interface UserInfo {
    id: number
    username: string
    name: string
    avatar_template?: string
    trust_level?: number
    active?: boolean
    [key: string]: any
}

export interface AuthStatusResponse {
    authenticated: boolean
    userId?: number
    username?: string
    name?: string
}

export interface UserInfoResponse {
    authenticated: boolean
    user: UserInfo | null
}

/**
 * OAuth 认证 API
 */
export const authApi = {
    /**
     * 检查认证状态
     */
    checkAuthStatus(): Promise<AuthStatusResponse> {
        return apiClient.get<AuthStatusResponse>('/auth/status').then((res) => res.data)
    },

    /**
     * 获取完整用户信息
     */
    getUserInfo(): Promise<UserInfoResponse> {
        return apiClient.get<UserInfoResponse>('/user').then((res) => res.data)
    },

    /**
     * 登出
     */
    logout(): Promise<{ success: boolean; message: string }> {
        return apiClient.post('/auth/logout').then((res) => res.data)
    },

    /**
     * 获取 OAuth2 登录 URL
     */
    getLoginUrl(): string {
        return 'http://muybaby.muybaby.icu/oauth2/authorization/linuxdo'  // 后端运行在 8080 端口
    }
}
