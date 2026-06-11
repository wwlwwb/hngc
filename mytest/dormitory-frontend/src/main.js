import Vue from 'vue'
import App from './App.vue'
import router from './router'
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import axios from 'axios'

Vue.config.productionTip = false

// 配置后端 API 基础地址
axios.defaults.baseURL = 'http://localhost:8081/dms'
axios.defaults.timeout = 15000

// 挂载到 Vue 原型
Vue.prototype.$http = axios

// 请求拦截器：自动携带 token
axios.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = token
    }
    return config
  },
  error => {
    console.error('请求错误:', error)
    return Promise.reject(error)
  }
)

// 响应拦截器：统一处理错误
axios.interceptors.response.use(
  response => {
    return response
  },
  error => {
    if (error.response) {
      const { status, data } = error.response
      if (status === 401) {
        localStorage.removeItem('token')
        if (router.currentRoute.path !== '/login') {
          router.push('/login')
        }
      }
      // 如果后端返回了错误信息，直接传递
      if (data && data.message) {
        error.message = data.message
      }
    } else if (error.code === 'ECONNABORTED') {
      error.message = '请求超时，请稍后重试'
    }
    return Promise.reject(error)
  }
)

Vue.use(ElementUI)

new Vue({
  router,
  render: h => h(App),
}).$mount('#app')
