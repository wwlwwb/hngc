<template>
  <div class="login-container">
    <div class="login-wrapper">
      <div class="login-header">
        <h1>高校宿舍管理系统</h1>
        <p>Dormitory Management System</p>
      </div>
      <el-card class="login-card" shadow="always">
        <h2>用户登录</h2>
        <el-form :model="loginForm" :rules="rules" ref="loginForm" @submit.native.prevent="submitLogin">
          <el-form-item prop="username">
            <el-input
              v-model="loginForm.username"
              placeholder="请输入用户名"
              prefix-icon="el-icon-user-solid"
              size="medium"
            ></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input
              v-model="loginForm.password"
              type="password"
              placeholder="请输入密码"
              prefix-icon="el-icon-lock"
              size="medium"
              show-password
              @keyup.enter.native="submitLogin"
            ></el-input>
          </el-form-item>
          <el-form-item>
            <el-button
              type="primary"
              style="width:100%;"
              @click="submitLogin"
              size="medium"
              :loading="loading"
            >登 录</el-button>
          </el-form-item>
        </el-form>
      </el-card>
      <div class="login-footer">
        <span>© 2025 高校宿舍管理系统</span>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      loading: false,
      loginForm: { username: '', password: '' },
      rules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 3, message: '密码长度不能少于3位', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    submitLogin() {
      this.$refs.loginForm.validate(async valid => {
        if (!valid) return
        this.loading = true
        try {
          const res = await this.$http.post('/user/login', this.loginForm)
          if (res.data.status) {
            const token = res.data.data.token || res.data.data
            localStorage.setItem('token', token)
            this.$http.defaults.headers.common['Authorization'] = token
            this.$message.success('登录成功，欢迎回来！')
            this.$router.push('/user')
          } else {
            this.$message.error(res.data.message || '用户名或密码错误')
          }
        } catch (e) {
          this.$message.error('登录失败，无法连接到服务器')
        } finally {
          this.loading = false
        }
      })
    }
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  position: relative;
}
.login-container::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1440 320"><path fill="rgba(255,255,255,0.05)" d="M0,96L48,112C96,128,192,160,288,186.7C384,213,480,235,576,213.3C672,192,768,128,864,128C960,128,1056,192,1152,208C1248,224,1344,192,1392,176L1440,160L1440,320L1392,320C1344,320,1248,320,1152,320C1056,320,960,320,864,320C768,320,672,320,576,320C480,320,384,320,288,320C192,320,96,320,48,320L0,320Z"></path></svg>') no-repeat bottom;
  background-size: cover;
}
.login-wrapper {
  z-index: 1;
}
.login-header {
  text-align: center;
  margin-bottom: 30px;
  color: #fff;
}
.login-header h1 {
  font-size: 32px;
  font-weight: 600;
  margin-bottom: 8px;
}
.login-header p {
  font-size: 14px;
  opacity: 0.8;
  letter-spacing: 2px;
}
.login-card {
  width: 420px;
  border-radius: 8px;
}
.login-card h2 {
  text-align: center;
  margin-bottom: 24px;
  color: #333;
  font-weight: 500;
}
.login-footer {
  text-align: center;
  margin-top: 20px;
  color: rgba(255, 255, 255, 0.7);
  font-size: 12px;
}
</style>
