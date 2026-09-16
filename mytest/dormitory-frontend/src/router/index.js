import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '@/views/Login.vue'
import UserManage from '@/views/user/index'
import BuildingManage from '@/views/building/index'
import DormitoryManage from '@/views/dormitory/index'
import StudentManage from '@/views/student/index'
import AbsentManage from '@/views/absent/index'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/',
    redirect: '/user'
  },
  {
    path: '/user',
    name: 'User',
    component: UserManage,
    meta: { title: '用户管理', requiresAuth: true }
  },
  {
    path: '/building',
    name: 'Building',
    component: BuildingManage,
    meta: { title: '楼宇管理', requiresAuth: true }
  },
  {
    path: '/dormitory',
    name: 'Dormitory',
    component: DormitoryManage,
    meta: { title: '宿舍管理', requiresAuth: true }
  },
  {
    path: '/student',
    name: 'Student',
    component: StudentManage,
    meta: { title: '学生管理', requiresAuth: true }
  },
  {
    path: '/absent',
    name: 'Absent',
    component: AbsentManage,
    meta: { title: '缺勤管理', requiresAuth: true }
  },
  {
    path: '*',
    redirect: '/user'
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

// 路由守卫：未登录不能访问需要认证的页面
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  // 设置页面标题
  if (to.meta && to.meta.title) {
    document.title = to.meta.title + ' - 宿舍管理系统'
  }
  if (to.meta && to.meta.requiresAuth) {
    if (token) {
      next()
    } else {
      next({
        path: '/login',
        query: { redirect: to.fullPath }
      })
    }
  } else {
    // 已登录用户访问登录页，重定向到首页
    if (to.path === '/login' && token) {
      next('/user')
    } else {
      next()
    }
  }
})

export default router
