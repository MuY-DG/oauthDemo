import axios from 'axios'

// 创建 axios 实例
const apiClient = axios.create({
    baseURL: 'http://muybaby.muybaby.icu/api',  // 后端运行在 8080 端口
    withCredentials: true, // 允许携带 Cookie（重要！）
    timeout: 10000,
    headers: {
        'Content-Type': 'application/json'
    }
})

// 请求拦截器
apiClient.interceptors.request.use(
    (config) => {
        console.log('发送请求:', config.method?.toUpperCase(), config.url)
        return config
    },
    (error) => {
        console.error('请求错误:', error)
        return Promise.reject(error)
    }
)

// 响应拦截器
apiClient.interceptors.response.use(
    (response) => {
        console.log('收到响应:', response.status, response.data)
        return response
    },
    (error) => {
        console.error('响应错误:', error.response?.status, error.message)
        if (error.response?.status === 401) {
            console.warn('未授权，需要登录')
        }
        return Promise.reject(error)
    }
)

export default apiClient
