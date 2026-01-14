<template>
  <div class="user-manage">
    <!-- 搜索栏 -->
    <el-form :inline="true" :model="searchForm" class="search-form">
      <el-form-item label="用户名">
        <el-input v-model="searchForm.username" placeholder="请输入用户名"></el-input>
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="searchForm.status" placeholder="请选择状态">
          <el-option label="正常" value="1"></el-option>
          <el-option label="禁用" value="0"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="getUserList">查询</el-button>
        <el-button @click="resetSearch">重置</el-button>
        <el-button type="success" @click="handleAdd">新增</el-button>
      </el-form-item>
    </el-form>

    <!-- 表格 -->
    <el-table :data="userList" border stripe style="width: 100%" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55"></el-table-column>
      <el-table-column prop="uid" label="ID" width="80"></el-table-column>
      <el-table-column prop="username" label="用户名"></el-table-column>
      <el-table-column prop="phone" label="手机号"></el-table-column>
      <el-table-column prop="age" label="年龄" width="80"></el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
            {{ scope.row.status === 1 ? '正常' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template slot-scope="scope">
          <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <el-pagination
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
      :current-page="currentPage"
      :page-sizes="[10, 20, 50, 100]"
      :page-size="pageSize"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      style="margin-top: 20px; text-align: right;"
    ></el-pagination>

    <!-- 新增/编辑弹窗 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
      @close="resetDialogForm"
    >
      <el-form
        ref="dialogForm"
        :model="dialogForm"
        :rules="dialogRules"
        label-width="80px"
      >
        <el-form-item label="用户名" prop="username">
          <el-input v-model="dialogForm.username"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password" v-if="isAdd">
          <el-input v-model="dialogForm.password" type="password"></el-input>
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="dialogForm.email"></el-input>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input v-model="dialogForm.age" type="number"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="dialogForm.status">
            <el-option label="正常" value="1"></el-option>
            <el-option label="禁用" value="0"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'UserManage',
  data() {
    return {
      // 搜索表单
      searchForm: {
        username: '',
        status: ''
      },
      // 用户列表
      userList: [],
      // 分页参数
      currentPage: 1,
      pageSize: 10,
      total: 0,
      // 弹窗相关
      dialogVisible: false,
      dialogTitle: '',
      isAdd: true, // 是否新增
      dialogForm: {
        id: '',
        username: '',
        password: '',
        email: '',
        age: '',
        status: '1'
      },
      // 表单校验规则
      dialogRules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' },
          { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
        ],
        age: [{ required: true, message: '请输入年龄', trigger: 'blur' }]
      },
      // 批量选择的行
      selectedRows: []
    }
  },
  created() {
    this.getUserList()
  },
  methods: {
    // 获取用户列表（模拟接口）
    async getUserList() {
      try {
        // 模拟请求后端分页接口
        const res = await this.$axios.get('/user/page', {
          params: {
            pageNum: this.currentPage,
            pageSize: this.pageSize,
            ...this.searchForm
          }
        })
        console.log( 'res ='+ JSON.stringify(res.data))
        this.userList = res.data.records
        this.total = res.data.total
        console.log( 'size ='+ this.userList)
        // 模拟数据
        // this.userList = [
        //   { id: 1, username: 'admin', email: 'admin@test.com', age: 28, status: 1 },
        //   { id: 2, username: 'user1', email: 'user1@test.com', age: 22, status: 1 },
        //   { id: 3, username: 'user2', email: 'user2@test.com', age: 30, status: 0 }
        // ]
        // this.total = 3
      } catch (error) {
        this.$message.error('获取用户列表失败')
        console.error(error)
      }
    },
    // 重置搜索
    resetSearch() {
      this.searchForm = {
        username: '',
        status: ''
      }
      this.getUserList()
    },
    // 分页大小改变
    handleSizeChange(val) {
      this.pageSize = val
      this.getUserList()
    },
    // 当前页改变
    handleCurrentChange(val) {
      this.currentPage = val
      this.getUserList()
    },
    // 批量选择
    handleSelectionChange(val) {
      this.selectedRows = val
    },
    // 新增
    handleAdd() {
      this.isAdd = true
      this.dialogTitle = '新增用户'
      this.dialogVisible = true
    },
    // 编辑
    handleEdit(row) {
      this.isAdd = false
      this.dialogTitle = '编辑用户'
      this.dialogForm = { ...row }
      this.dialogVisible = true
    },
    // 删除
    handleDelete(row) {
      this.$confirm('确定要删除该用户吗？', '提示', {
        type: 'warning'
      }).then(async () => {
        try {
          // 模拟删除请求
          // await this.$axios.delete(`/user/${row.id}`)
          this.$message.success('删除成功')
          this.getUserList()
        } catch (error) {
          this.$message.error('删除失败')
          console.error(error)
        }
      })
    },
    // 保存新增/编辑
    handleSave() {
      this.$refs.dialogForm.validate(async (valid) => {
        if (valid) {
          try {
            if (this.isAdd) {
              // 模拟新增请求
              // await this.$axios.post('/user', this.dialogForm)
            } else {
              // 模拟编辑请求
              // await this.$axios.put(`/user/${this.dialogForm.id}`, this.dialogForm)
            }
            this.dialogVisible = false
            this.$message.success(this.isAdd ? '新增成功' : '编辑成功')
            this.getUserList()
          } catch (error) {
            this.$message.error(this.isAdd ? '新增失败' : '编辑失败')
            console.error(error)
          }
        }
      })
    },
    // 重置弹窗表单
    resetDialogForm() {
      this.dialogForm = {
        id: '',
        username: '',
        password: '',
        email: '',
        age: '',
        status: '1'
      }
      this.$refs.dialogForm.clearValidate()
    }
  }
}
</script>

<style scoped>
.search-form {
  margin-bottom: 20px;
}
</style>