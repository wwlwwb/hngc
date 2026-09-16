<template>
  <div class="page-container">
    <el-card shadow="never">
      <div slot="header" class="card-header">
        <span>楼宇管理</span>
      </div>

      <el-row :gutter="20">
        <el-col :span="6">
          <el-input v-model="searchName" placeholder="楼宇名称（模糊）" clearable @keyup.enter.native="search(1)"></el-input>
        </el-col>
        <el-col :span="6">
          <el-input v-model="searchAdminId" placeholder="管理员ID（精确）" clearable @keyup.enter.native="search(1)"></el-input>
        </el-col>
        <el-col :span="12">
          <el-button type="primary" icon="el-icon-search" @click="search(1)">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="resetSearch">重置</el-button>
          <el-button type="success" icon="el-icon-plus" @click="openAddDialog">新增楼宇</el-button>
        </el-col>
      </el-row>

      <el-table
        :data="tableData"
        v-loading="tableLoading"
        border
        stripe
        style="margin-top:20px;"
        element-loading-text="数据加载中..."
      >
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="name" label="楼宇名称" min-width="120"></el-table-column>
        <el-table-column prop="introduction" label="介绍" min-width="200" show-overflow-tooltip></el-table-column>
        <el-table-column prop="adminId" label="管理员ID" width="100"></el-table-column>
        <el-table-column prop="createTime" label="创建时间" min-width="160"></el-table-column>
        <el-table-column label="操作" width="160" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" size="small" icon="el-icon-edit" @click="openEditDialog(scope.row)">编辑</el-button>
            <el-button type="text" size="small" style="color:#F56C6C;" icon="el-icon-delete" @click="deleteBuilding(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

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

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px" :close-on-click-modal="false">
      <el-form :model="form" :rules="formRules" ref="dialogForm" label-width="100px">
        <el-form-item label="楼宇名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入楼宇名称"></el-input>
        </el-form-item>
        <el-form-item label="介绍">
          <el-input type="textarea" v-model="form.introduction" placeholder="请输入楼宇介绍" :rows="3"></el-input>
        </el-form-item>
        <el-form-item label="管理员ID">
          <el-input v-model.number="form.adminId" placeholder="请输入管理员ID（数字）"></el-input>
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
export default {
  data() {
    return {
      searchName: '',
      searchAdminId: '',
      tableData: [],
      tableLoading: false,
      submitLoading: false,
      currentPage: 1,
      pageSize: 5,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      form: { id: null, name: '', introduction: '', adminId: '' },
      formRules: {
        name: [{ required: true, message: '请输入楼宇名称', trigger: 'blur' }]
      }
    }
  },
  mounted() {
    this.search(1)
  },
  methods: {
    async search(page) {
      this.currentPage = page
      this.tableLoading = true
      try {
        const res = await this.$http.post('/building/getAllByCon', {
          name: this.searchName,
          adminId: this.searchAdminId ? parseInt(this.searchAdminId) : null,
          pageNo: this.currentPage,
          size: this.pageSize
        })
        if (res.data.status) {
          this.tableData = res.data.data.data || []
          this.total = res.data.data.count || 0
        } else {
          this.$message.error(res.data.message || '查询失败')
        }
      } catch (e) {
        this.$message.error('网络错误，请稍后重试')
      } finally {
        this.tableLoading = false
      }
    },
    resetSearch() {
      this.searchName = ''
      this.searchAdminId = ''
      this.search(1)
    },
    openAddDialog() {
      this.form = { id: null, name: '', introduction: '', adminId: '' }
      this.dialogTitle = '新增楼宇'
      this.dialogVisible = true
    },
    openEditDialog(row) {
      this.form = { ...row }
      this.dialogTitle = '编辑楼宇'
      this.dialogVisible = true
    },
    async submitForm() {
      try {
        await this.$refs.dialogForm.validate()
      } catch (e) { return }
      this.submitLoading = true
      try {
        const url = this.form.id ? '/building/update' : '/building/add'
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
    async deleteBuilding(id) {
      try {
        await this.$confirm('确定删除该楼宇吗？关联的宿舍也可能受到影响。', '提示', { type: 'warning' })
        const res = await this.$http.post('/building/delById', null, { params: { id } })
        if (res.data.status) {
          this.$message.success('删除成功')
          if (this.tableData.length === 1 && this.currentPage > 1) {
            this.search(this.currentPage - 1)
          } else {
            this.search(this.currentPage)
          }
        } else {
          this.$message.error(res.data.message || '删除失败')
        }
      } catch (e) {
        if (e !== 'cancel') {
          console.error('删除失败:', e)
        }
      }
    },
    handleSizeChange(size) {
      this.pageSize = size
      this.search(1)
    },
    handleCurrentChange(page) {
      this.search(page)
    }
  }
}
</script>

<style scoped>
.page-container { max-width: 1400px; }
.card-header { display: flex; align-items: center; font-size: 16px; font-weight: 600; }
</style>
