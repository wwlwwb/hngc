<template>
  <div id="app">
    <!-- 登录页不显示侧边栏 -->
    <template v-if="isLoggedIn">
      <el-container style="height:100vh;">
        <!-- 侧边栏 -->
        <el-aside width="220px" style="background:#304156;">
          <div class="logo">
            <h3>宿舍管理系统</h3>
          </div>
          <el-menu
            :default-active="$route.path"
            router
            background-color="#304156"
            text-color="#bfcbd9"
            active-text-color="#409EFF"
            style="border-right:none;"
          >
            <el-menu-item index="/user">
              <i class="el-icon-user-solid"></i>
              <span>用户管理</span>
            </el-menu-item>
            <el-menu-item index="/building">
              <i class="el-icon-office-building"></i>
              <span>楼宇管理</span>
            </el-menu-item>
            <el-menu-item index="/dormitory">
              <i class="el-icon-house"></i>
              <span>宿舍管理</span>
            </el-menu-item>
            <el-menu-item index="/student">
              <i class="el-icon-user"></i>
              <span>学生管理</span>
            </el-menu-item>
            <el-menu-item index="/absent">
              <i class="el-icon-warning-outline"></i>
              <span>缺勤管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>

        <!-- 右侧内容 -->
        <el-container>
          <!-- 顶部栏 -->
          <el-header style="background:#fff; border-bottom:1px solid #e6e6e6; display:flex; align-items:center; justify-content:space-between; padding:0 20px;">
            <div>
              <el-breadcrumb separator="/">
                <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
                <el-breadcrumb-item>{{ currentPageName }}</el-breadcrumb-item>
              </el-breadcrumb>
            </div>
            <div>
              <el-dropdown @command="handleCommand">
                <span class="user-info">
                  <i class="el-icon-user-solid"></i> 管理员 <i class="el-icon-arrow-down"></i>
                </span>
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item command="logout">退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
            </div>
          </el-header>

          <!-- 主内容 -->
          <el-main style="background:#f0f2f5;">
            <router-view />
          </el-main>
        </el-container>
      </el-container>
    </template>

    <!-- 登录页 -->
    <template v-else>
      <router-view />
    </template>
  </div>
</template>

<script>
export default {
  computed: {
    isLoggedIn() {
      return !!localStorage.getItem('token')
    },
    currentPageName() {
      const nameMap = {
        '/user': '用户管理',
        '/building': '楼宇管理',
        '/dormitory': '宿舍管理',
        '/student': '学生管理',
        '/absent': '缺勤管理'
      }
      return nameMap[this.$route.path] || '首页'
    }
  },
  methods: {
    handleCommand(command) {
      if (command === 'logout') {
        this.logout()
      }
    },
    logout() {
      this.$confirm('确定退出登录吗？', '提示', { type: 'warning' }).then(() => {
        localStorage.removeItem('token')
        this.$router.push('/login')
        this.$message.success('已退出登录')
      }).catch(() => {})
    }
  }
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
body {
  background: #f0f2f5;
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', Arial, sans-serif;
}
.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #263445;
}
.logo h3 {
  color: #fff;
  font-size: 18px;
  font-weight: 600;
}
.user-info {
  color: #333;
  cursor: pointer;
  font-size: 14px;
}
.el-aside {
  overflow-x: hidden;
}
</style>
