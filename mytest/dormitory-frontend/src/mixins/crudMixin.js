/**
 * CRUD 通用混入 - 提供分页查询、增删改查的通用逻辑
 * 使用方式：在组件中混入此对象，并覆盖需要的配置项
 */
export default {
  data() {
    return {
      // 分页相关
      currentPage: 1,
      pageSize: 5,
      total: 0,
      // 表格数据
      tableData: [],
      tableLoading: false,
      // 对话框
      dialogVisible: false,
      dialogTitle: '',
      submitLoading: false,
      // 表单（子组件覆盖）
      form: {},
      // API 路径前缀（子组件覆盖）
      apiPrefix: ''
    }
  },
  methods: {
    /**
     * 构建搜索参数（子组件需覆盖此方法）
     */
    buildSearchParams() {
      return {
        pageNo: this.currentPage,
        size: this.pageSize
      }
    },

    /**
     * 查询数据
     */
    async search(page = 1) {
      this.currentPage = page
      this.tableLoading = true
      try {
        const params = this.buildSearchParams()
        const res = await this.$http.post(`${this.apiPrefix}/getAllByCon`, params)
        if (res.data.status) {
          this.tableData = res.data.data.data || []
          this.total = res.data.data.count || 0
        } else {
          this.$message.error(res.data.message || '查询失败')
        }
      } catch (e) {
        console.error('查询失败:', e)
        this.$message.error('网络错误，请稍后重试')
      } finally {
        this.tableLoading = false
      }
    },

    /**
     * 重置搜索
     */
    resetSearch() {
      // 子组件覆盖此方法
    },

    /**
     * 打开新增对话框
     */
    openAddDialog() {
      this.resetForm()
      this.dialogTitle = '新增'
      this.dialogVisible = true
    },

    /**
     * 打开编辑对话框
     */
    openEditDialog(row) {
      this.form = { ...row }
      this.dialogTitle = '编辑'
      this.dialogVisible = true
    },

    /**
     * 重置表单
     */
    resetForm() {
      this.form = {}
    },

    /**
     * 提交表单
     */
    async submitForm() {
      this.submitLoading = true
      try {
        const url = this.form.id ? `${this.apiPrefix}/update` : `${this.apiPrefix}/add`
        const res = await this.$http.post(url, this.form)
        if (res.data.status) {
          this.$message.success(res.data.message || '操作成功')
          this.dialogVisible = false
          this.search(this.currentPage)
        } else {
          this.$message.error(res.data.message || '操作失败')
        }
      } catch (e) {
        console.error('提交失败:', e)
        this.$message.error('网络错误，请稍后重试')
      } finally {
        this.submitLoading = false
      }
    },

    /**
     * 删除
     */
    async deleteItem(id, name = '该记录') {
      try {
        await this.$confirm(`确定删除${name}吗？`, '提示', { type: 'warning' })
        const res = await this.$http.post(`${this.apiPrefix}/delById`, null, { params: { id } })
        if (res.data.status) {
          this.$message.success('删除成功')
          // 如果当前页数据删完，回到上一页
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

    /**
     * 分页大小改变
     */
    handleSizeChange(size) {
      this.pageSize = size
      this.search(1)
    },

    /**
     * 当前页改变
     */
    handleCurrentChange(page) {
      this.search(page)
    }
  }
}
