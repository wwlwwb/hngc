<template>
  <div class="page-container">
    <el-card shadow="never">
      <div slot="header" class="card-header">
        <span>学生管理</span>
      </div>

      <el-row :gutter="20">
        <el-col :span="5">
          <el-input v-model="searchName" placeholder="姓名（模糊）" clearable @keyup.enter.native="search(1)"></el-input>
        </el-col>
        <el-col :span="5">
          <el-select v-model="searchGender" placeholder="性别" clearable style="width:100%">
            <el-option label="男" value="男"></el-option>
            <el-option label="女" value="女"></el-option>
          </el-select>
        </el-col>
        <el-col :span="5">
          <el-select v-model="searchState" placeholder="状态" clearable style="width:100%">
            <el-option label="入住" value="入住"></el-option>
            <el-option label="迁出" value="迁出"></el-option>
          </el-select>
        </el-col>
        <el-col :span="9">
          <el-button type="primary" icon="el-icon-search" @click="search(1)">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="resetSearch">重置</el-button>
          <el-button type="success" icon="el-icon-plus" @click="openAddDialog">新增学生</el-button>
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
        <el-table-column prop="number" label="学号" min-width="120"></el-table-column>
        <el-table-column prop="name" label="姓名" min-width="100"></el-table-column>
        <el-table-column prop="gender" label="性别" width="60"></el-table-column>
        <el-table-column prop="dormitoryId" label="宿舍ID" width="80"></el-table-column>
        <el-table-column prop="state" label="状态" width="80">
          <template slot-scope="scope">
            <el-tag :type="scope.row.state === '入住' ? 'success' : 'info'" size="small">
              {{ scope.row.state }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createDate" label="登记日期" min-width="160"></el-table-column>
        <el-table-column label="操作" width="160" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" size="small" icon="el-icon-edit" @click="openEditDialog(scope.row)">编辑</el-button>
            <el-button type="text" size="small" style="color:#F56C6C;" icon="el-icon-delete" @click="deleteStudent(scope.row.id)">删除</el-button>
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
        <el-form-item label="学号" prop="number">
          <el-input v-model="form.number" placeholder="请输入学号"></el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="form.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="宿舍ID">
          <el-input v-model.number="form.dormitoryId" placeholder="请输入宿舍ID（数字）"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.state" style="width:100%">
            <el-option label="入住" value="入住"></el-option>
            <el-option label="迁出" value="迁出"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="登记日期">
          <el-date-picker
            v-model="form.createDate"
            type="datetime"
            placeholder="选择日期"
            value-format="yyyy-MM-dd HH:mm:ss"
            style="width:100%"
          ></el-date-picker>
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
      searchGender: '',
      searchState: '',
      tableData: [],
      tableLoading: false,
      submitLoading: false,
      currentPage: 1,
      pageSize: 5,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      form: { id: null, number: '', name: '', gender: '男', dormitoryId: '', state: '入住', createDate: '' },
      formRules: {
        number: [{ required: true, message: '请输入学号', trigger: 'blur' }],
        name: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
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
        const res = await this.$http.post('/student/getAllByCon', {
          name: this.searchName,
          gender: this.searchGender,
          state: this.searchState,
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
      this.searchGender = ''
      this.searchState = ''
      this.search(1)
    },
    openAddDialog() {
      this.form = { id: null, number: '', name: '', gender: '男', dormitoryId: '', state: '入住', createDate: '' }
      this.dialogTitle = '新增学生'
      this.dialogVisible = true
    },
    openEditDialog(row) {
      this.form = { ...row }
      this.dialogTitle = '编辑学生'
      this.dialogVisible = true
    },
    async submitForm() {
      try {
        await this.$refs.dialogForm.validate()
      } catch (e) { return }
      this.submitLoading = true
      try {
        const url = this.form.id ? '/student/update' : '/student/add'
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
    async deleteStudent(id) {
      try {
        await this.$confirm('确定删除该学生记录吗？', '提示', { type: 'warning' })
        const res = await this.$http.post('/student/delById', null, { params: { id } })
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
