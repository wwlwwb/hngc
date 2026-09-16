<template>
  <div class="page-container">
    <el-card shadow="never">
      <div slot="header" class="card-header">
        <span>用户管理</span>
      </div>

      <!-- 搜索区域 -->
      <el-row :gutter="20">
        <el-col :span="6">
          <el-input v-model="searchUsername" placeholder="用户名（模糊搜索）" clearable @keyup.enter.native="search(1)"></el-input>
        </el-col>
        <el-col :span="6">
          <el-select v-model="searchFlag" placeholder="职务" clearable style="width:100%">
            <el-option label="宿舍管理员" :value="0"></el-option>
            <el-option label="系统管理员" :value="1"></el-option>
          </el-select>
        </el-col>
        <el-col :span="12">
          <el-button type="primary" icon="el-icon-search" @click="search(1)">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="resetSearch">重置</el-button>
          <el-button type="success" icon="el-icon-plus" @click="openAddDialog">新增用户</el-button>
        </el-col>
      </el-row>

      <!-- 表格 -->
      <el-table
        :data="tableData"
        v-loading="tableLoading"
        border
        stripe
        style="margin-top:20px;"
        element-loading-text="数据加载中..."
      >
        <el-table-column prop="id" label="编号" width="80"></el-table-column>
        <el-table-column prop="username" label="用户名" min-width="120"></el-table-column>
        <el-table-column prop="name" label="真实姓名" min-width="120"></el-table-column>
        <el-table-column prop="gender" label="性别" width="80"></el-table-column>
        <el-table-column prop="telephone" label="联系电话" min-width="120"></el-table-column>
        <el-table-column prop="flag" label="职务" width="120">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.flag === 1" type="success" size="small">系统管理员</el-tag>
            <el-tag v-else type="info" size="small">宿舍管理员</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" min-width="160"></el-table-column>
        <el-table-column label="操作" width="160" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" size="small" icon="el-icon-edit" @click="openEditDialog(scope.row)">编辑</el-button>
            <el-button type="text" size="small" style="color:#F56C6C;" icon="el-icon-delete" @click="deleteItem(scope.row.id, '该用户')">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="currentPage"
        :page-sizes="[5, 10, 20, 50]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        style="margin-top:20px; text-align:right;">
      </el-pagination>
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="520px" :close-on-click-modal="false">
      <el-form :model="form" :rules="formRules" ref="dialogForm" label-width="100px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="form.password"
            type="password"
            show-password
            :placeholder="form.id ? '留空则不修改密码' : '请输入密码'"
          ></el-input>
        </el-form-item>
        <el-form-item label="真实姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入真实姓名"></el-input>
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="form.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.telephone" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="职务" prop="flag">
          <el-select v-model="form.flag" placeholder="请选择职务" style="width:100%">
            <el-option label="宿舍管理员" :value="0"></el-option>
            <el-option label="系统管理员" :value="1"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitForm" :loading="submitLoading">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import crudMixin from '@/mixins/crudMixin'

export default {
  mixins: [crudMixin],
  data() {
    return {
      // 搜索条件
      searchUsername: '',
      searchFlag: null,
      // 表单校验规则
      formRules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
        ],
        name: [{ required: true, message: '请输入真实姓名', trigger: 'blur' }],
        flag: [{ required: true, message: '请选择职务', trigger: 'change' }]
      }
    }
  },
  created() {
    this.apiPrefix = '/user'
  },
  mounted() {
    this.search(1)
  },
  methods: {
    buildSearchParams() {
      return {
        username: this.searchUsername,
        flag: this.searchFlag !== null && this.searchFlag !== '' ? parseInt(this.searchFlag) : null,
        pageNo: this.currentPage,
        size: this.pageSize
      }
    },
    resetSearch() {
      this.searchUsername = ''
      this.searchFlag = null
      this.search(1)
    },
    resetForm() {
      this.form = {
        id: null,
        username: '',
        password: '',
        name: '',
        gender: '男',
        telephone: '',
        flag: 0,
        oldUserName: ''
      }
    },
    openEditDialog(row) {
      this.form = { ...row, oldUserName: row.username }
      // flag 保持为整数
      this.form.flag = parseInt(row.flag)
      // 编辑时清空密码（不修改密码）
      this.form.password = ''
      // 编辑时密码非必填
      this.formRules.password[0].required = false
      this.dialogTitle = '编辑用户'
      this.dialogVisible = true
    },
    openAddDialog() {
      this.resetForm()
      this.formRules.password[0].required = true
      this.dialogTitle = '新增用户'
      this.dialogVisible = true
    },
    async submitForm() {
      // 编辑时如果没有填写密码则不校验
      if (this.form.id && !this.form.password) {
        this.formRules.password[0].required = false
      }
      try {
        const valid = await this.$refs.dialogForm.validate()
        if (!valid) return
      } catch (e) {
        return
      }
      this.submitLoading = true
      try {
        const url = this.form.id ? '/user/update' : '/user/add'
        const res = await this.$http.post(url, this.form)
        if (res.data.status) {
          this.$message.success(res.data.message || '操作成功')
          this.dialogVisible = false
          this.search(this.currentPage)
        } else {
          this.$message.error(res.data.message || '操作失败')
        }
      } catch (e) {
        this.$message.error('网络错误，请稍后重试')
      } finally {
        this.submitLoading = false
      }
    },
    async deleteItem(id) {
      try {
        await this.$confirm('确定删除该用户吗？', '提示', { type: 'warning' })
        const res = await this.$http.post('/user/delById', null, { params: { id } })
        if (res.data.status) {
          this.$message.success('删除成功')
          this.search(this.currentPage)
        } else {
          this.$message.error(res.data.message || '删除失败')
        }
      } catch (e) {
        if (e !== 'cancel') {
          console.error('删除失败:', e)
        }
      }
    }
  }
}
</script>

<style scoped>
.page-container {
  max-width: 1400px;
}
.card-header {
  display: flex;
  align-items: center;
  font-size: 16px;
  font-weight: 600;
}
</style>
