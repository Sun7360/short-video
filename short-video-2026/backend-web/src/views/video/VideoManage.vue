<template>
  <div class="video-manage">
    <!-- 搜索栏 -->
    <el-form :inline="true" :model="searchForm" class="search-form">
      <el-form-item label="视频名称">
        <el-input v-model="searchForm.name" placeholder="请输入视频名称"></el-input>
      </el-form-item>
      <el-form-item label="分类">
        <el-select v-model="searchForm.category" placeholder="请选择分类">
          <el-option label="科技" value="tech"></el-option>
          <el-option label="娱乐" value="ent"></el-option>
          <el-option label="教育" value="edu"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="getVideoList">查询</el-button>
        <el-button @click="resetSearch">重置</el-button>
        <el-button type="success" @click="handleUpload">上传视频</el-button>
      </el-form-item>
    </el-form>

    <!-- 表格 -->
    <el-table :data="videoList" border stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="80"></el-table-column>
      <el-table-column prop="name" label="视频名称"></el-table-column>
      <el-table-column prop="category" label="分类" width="100">
        <template slot-scope="scope">
          <el-tag>
            {{ 
              scope.row.category === 'tech' ? '科技' : 
              scope.row.category === 'ent' ? '娱乐' : '教育' 
            }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="size" label="大小(MB)" width="100"></el-table-column>
      <el-table-column prop="createTime" label="上传时间" width="180"></el-table-column>
      <el-table-column label="操作" width="200">
        <template slot-scope="scope">
          <el-button size="mini" type="primary" @click="handlePreview(scope.row)">预览</el-button>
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

    <!-- 上传弹窗 -->
    <el-dialog
      title="上传视频"
      :visible.sync="uploadDialogVisible"
      width="600px"
    >
      <el-upload
        class="upload-demo"
        drag
        action="http://localhost:8080/api/video/upload"
        :on-success="uploadSuccess"
        :on-error="uploadError"
        :before-upload="beforeUpload"
      >
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div class="el-upload__tip" slot="tip">
          仅支持mp4、avi格式，单个文件不超过100MB
        </div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button @click="uploadDialogVisible = false">取消</el-button>
      </div>
    </el-dialog>

    <!-- 预览弹窗 -->
    <el-dialog
      title="视频预览"
      :visible.sync="previewDialogVisible"
      width="800px"
    >
      <video
        :src="previewUrl"
        controls
        width="100%"
        style="max-height: 400px;"
      >
        您的浏览器不支持视频播放
      </video>
      <div slot="footer" class="dialog-footer">
        <el-button @click="previewDialogVisible = false">关闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'VideoManage',
  data() {
    return {
      // 搜索表单
      searchForm: {
        name: '',
        category: ''
      },
      // 视频列表
      videoList: [],
      // 分页参数
      currentPage: 1,
      pageSize: 10,
      total: 0,
      // 上传弹窗
      uploadDialogVisible: false,
      // 预览弹窗
      previewDialogVisible: false,
      previewUrl: ''
    }
  },
  created() {
    this.getVideoList()
  },
  methods: {
    // 获取视频列表（模拟接口）
    async getVideoList() {
      try {
        // 模拟请求后端分页接口
        // const res = await this.$axios.get('/video/list', {
        //   params: {
        //     pageNum: this.currentPage,
        //     pageSize: this.pageSize,
        //     ...this.searchForm
        //   }
        // })
        // this.videoList = res.data.records
        // this.total = res.data.total

        // 模拟数据
        this.videoList = [
          { id: 1, name: 'Vue2教程', category: 'edu', size: 50, createTime: '2026-01-01 10:00:00', url: 'https://test.com/v1.mp4' },
          { id: 2, name: '科技前沿', category: 'tech', size: 80, createTime: '2026-01-02 14:00:00', url: 'https://test.com/v2.mp4' },
          { id: 3, name: '娱乐综艺', category: 'ent', size: 60, createTime: '2026-01-03 09:00:00', url: 'https://test.com/v3.mp4' }
        ]
        this.total = 3
      } catch (error) {
        this.$message.error('获取视频列表失败')
        console.error(error)
      }
    },
    // 重置搜索
    resetSearch() {
      this.searchForm = {
        name: '',
        category: ''
      }
      this.getVideoList()
    },
    // 分页大小改变
    handleSizeChange(val) {
      this.pageSize = val
      this.getVideoList()
    },
    // 当前页改变
    handleCurrentChange(val) {
      this.currentPage = val
      this.getVideoList()
    },
    // 上传视频
    handleUpload() {
      this.uploadDialogVisible = true
    },
    // 上传前校验
    beforeUpload(file) {
      const isVideo = ['video/mp4', 'video/avi'].includes(file.type)
      const isLt100M = file.size / 1024 / 1024 < 100

      if (!isVideo) {
        this.$message.error('仅支持mp4、avi格式的视频！')
        return false
      }
      if (!isLt100M) {
        this.$message.error('视频大小不能超过100MB！')
        return false
      }
      return true
    },
    // 上传成功
    uploadSuccess(res) {
      this.$message.success('视频上传成功')
      this.uploadDialogVisible = false
      this.getVideoList()
    },
    // 上传失败
    uploadError() {
      this.$message.error('视频上传失败')
    },
    // 预览视频
    handlePreview(row) {
      this.previewUrl = row.url
      this.previewDialogVisible = true
    },
    // 删除视频
    handleDelete(row) {
      this.$confirm('确定要删除该视频吗？', '提示', {
        type: 'warning'
      }).then(async () => {
        try {
          // 模拟删除请求
          // await this.$axios.delete(`/video/${row.id}`)
          this.$message.success('删除成功')
          this.getVideoList()
        } catch (error) {
          this.$message.error('删除失败')
          console.error(error)
        }
      })
    }
  }
}
</script>

<style scoped>
.search-form {
  margin-bottom: 20px;
}
.upload-demo {
  margin-bottom: 20px;
}
</style>