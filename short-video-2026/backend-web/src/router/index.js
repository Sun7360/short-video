import Vue from 'vue'
import Router from 'vue-router'
import Login from '@/views/login/Login'
import Home from '@/views/home/Home'
import UserManage from '@/views/user/UserManage'
import VideoManage from '@/views/video/VideoManage'

Vue.use(Router)

const router = new Router({
  mode: 'history', // 可选，去掉URL中的#，不影响核心功能
  routes: [
    {
      path: '/',
      redirect: '/login' // 根路径重定向到登录页
    },
    {
      path: '/login',
      name: 'Login',
      component: Login // 确保Login组件路径正确
    },
    {
      path: '/home',
      name: 'Home',
      component: Home,
      meta: { requiresAuth: true },
      children: [
        { path: '/user-manage', name: 'UserManage', component: UserManage },
        { path: '/video-manage', name: 'VideoManage', component: VideoManage }
      ]
    },
    // 404页面（可选，防止路径错误）
    {
      path: '*',
      redirect: '/login'
    }
  ]
})

// 路由守卫逻辑保持不变
router.beforeEach((to, from, next) => {
  if (to.meta.title) {
    document.title = to.meta.title + ' | 管理后台'
  }
  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('token')
    if (!token) {
      next('/login')
    } else {
      next()
    }
  } else {
    next()
  }
})

export default router