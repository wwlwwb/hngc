<template>
  <div class="page-container">
    <el-card shadow="never">
      <div slot="header" class="card-header">
        <span>缺勤记录管理</span>
      </div>

      <el-row :gutter="20">
        <el-col :span="6">
          <el-input v-model="searchStudentId" placeholder="学生ID（精确）" clearable @keyup.enter.native="search(1)"></el-input>
        </el-col>
        <el-col :span="6">
          <el-input v-model="searchReason" placeholder="原因（模糊搜索）" clearable @keyup.enter.native="search(1)"></el-input>
        </el-col>
        <el-col :span="12">
          <el-button type="primary" icon="el-icon-search" @click="search(1)">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="resetSearch">重置</el-button>
          <el-button type="success" icon="el-icon-plus" @click="openAddDialog">新增记录</el-button>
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
        <el-table-column prop="id" label="ID" width="60"></el-table-column>
        <el-table-column prop="buildingId" label="楼宇ID" width="70"></el-table-column>
        <el-table-column prop="dormitoryId" label="宿舍ID" width="70"></el-table-column>
        <el-table-column prop="studentId" label="学生ID" width="70"></el-table-column>
        <el-table-column prop="dormitoryAdminId" label="管理员ID" width="80"></el-table-column>
        <el-table-column prop="createDate" label="缺勤日期" min-width="160"></el-table-column>
        <el-table-column prop="reason" label="原因" min-width="180" show-overflow-tooltip></el-table-column>
        <el-table-column label="操作" width="160" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" size="small" icon="el-icon-edit" @click="openEditDialog(scope.row)">编辑</el-button>
            <el-button type="text" size="small" style="color:#F56C6C;" icon="el-icon-delete" @click="deleteAbsent(scope.row.id)">删除</el-button>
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
      <el-form :model="form" :rules="formRules" ref="dialogForm" label-width="110px">
        <el-form-item label="楼宇ID">
          <el-input v-model.number="form.buildingId" placeholder="数字"></el-input>
        </el-form-item>
        <el-form-item label="宿舍ID">
          <el-input v-model.number="form.dormitoryId" placeholder="数字"></el-input>
        </el-form-item>
        <el-form-item label="学生ID" prop="studentId">
          <el-input v-model.number="form.studentId" placeholder="数字"></el-input>
        </el-form-item>
        <el-form-item label="管理员ID">
          <el-input v-model.number="form.dormitoryAdminId" placeholder="数字"></el-input>
        </el-form-item>
        <el-form-item label="缺勤日期">
          <el-date-picker
            v-model="form.createDate"
            type="datetime"
            placeholder="选择日期"
            value-format="yyyy-MM-dd HH:mm:ss"
            style="width:100%"
          ></el-date-picker>
        </el-form-item>
        <el-form-item label="原因">
          <el-input type="textarea" v-model="form.reason" placeholder="请输入缺勤原因" :rows="3"></el-input>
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
      searchStudentId: '',
      searchReason: '',
      tableData: [],
      tableLoading: false,
      submitLoading: false,
      currentPage: 1,
      pageSize: 5,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      form: { id: null, buildingId: '', dormitoryId: '', studentId: '', dormitoryAdminId: '', createDate: '', reason: '' },
      formRules: {
        studentId: [{ required: true, message: '请输入学生ID', trigger: 'blur' }]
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
        const res = await this.$http.post('/absent/getAllByCon', {
          studentId: this.searchStudentId ? parseInt(this.searchStudentId) : null,
          reason: this.searchReason,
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
      this.searchStudentId = ''
      this.searchReason = ''
      this.search(1)
    },
    openAddDialog() {
      this.form = { id: null, buildingId: '', dormitoryId: '', studentId: '', dormitoryAdminId: '', createDate: '', reason: '' }
      this.dialogTitle = '新增缺勤记录'
      this.dialogVisible = true
    },
    openEditDialog(row) {
      this.form = { ...row }
      this.dialogTitle = '编辑缺勤记录'
      this.dialogVisible = true
    },
    async submitForm() {
      try {
        await this.$refs.dialogForm.validate()
      } catch (e) { return }
      this.submitLoading = true
      try {
        const url = this.form.id ? '/absent/update' : '/absent/add'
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
    async deleteAbsent(id) {
      try {
        await this.$confirm('确定删除该缺勤记录吗？', '提示', { type: 'warning' })
        const res = await this.$http.post('/absent/delById', null, { params: { id } })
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
