<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-date-picker style="width: 240px; margin-right: 10px" v-model="data.date" type="date" placeholder="请选择日期查询" format="YYYY-MM-DD" value-format="YYYY-MM-DD" />
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd">新增</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange" style="width: 100%">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="userName" label="用户名称" v-if="data.user.role==='ADMIN'"></el-table-column>
        <el-table-column prop="fileName" label="文件名称"></el-table-column>
        <el-table-column prop="filePath" label="文件">
          <template #default="scope">
            <div v-if="scope.row.filePath">
              <el-link :href="scope.row.filePath" target="_blank" :underline="false">
                <el-icon><Document /></el-icon>
                <span>{{ scope.row.fileName || '查看文件' }}</span>
              </el-link>
            </div>
            <span v-else>无文件</span>
          </template>
        </el-table-column>
        <el-table-column prop="date" label="记录日期"></el-table-column>

        <el-table-column label="操作" width="100" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" circle :icon="Edit" @click="handleEdit(scope.row)"></el-button>
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="体检报告信息" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="120px" style="padding: 20px">
        <el-form-item prop="filePath" label="文件" class="upload-form-item">
          <div class="file-upload-container">
            <el-upload
                :action="baseUrl + '/files/upload'"
                :on-success="handleFileUpload"
                :before-upload="beforeFileUpload"
                :show-file-list="false"
                class="file-uploader"
            >
              <el-button type="primary">上传文件</el-button>
            </el-upload>
            <div class="upload-tips">支持PDF、Word、图片格式，大小不超过10MB</div>

            <div v-if="data.form.filePath" class="file-preview-card">
              <el-card shadow="hover" class="file-preview">
                <div class="file-info">
                  <el-icon class="file-icon"><Document /></el-icon>
                  <div class="file-details">
                    <div class="file-name">{{ data.form.fileName || '已上传文件' }}</div>
                    <el-link
                        :href="data.form.filePath"
                        target="_blank"
                        type="primary"
                        :underline="false"
                        class="view-link"
                    >
                      查看文件
                    </el-link>
                  </div>
                </div>
              </el-card>
            </div>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete, Edit, Document} from "@element-plus/icons-vue";

const baseUrl = import.meta.env.VITE_BASE_URL

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  date: null,
  ids: [],
  rules: {
    filePath: [
      { required: true, message: '请上传体检报告文件', trigger: 'change' }
    ],
  }
})

const formRef = ref()

// 日期格式化函数
const formatDate = (dateString) => {
  if (!dateString) return ''

  // 如果已经是 YYYY-MM-DD 格式，直接返回
  if (/^\d{4}-\d{2}-\d{2}$/.test(dateString)) {
    return dateString
  }

  // 处理 ISO 格式的日期
  const date = new Date(dateString)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')

  return `${year}-${month}-${day}`
}

const load = () => {
  request.get('/medicalReports/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      date: data.date,
      userId: data.user.role === 'ADMIN' ? null : data.user.id
    }
  }).then(res => {
    if (res.code === '200') {
      // 格式化日期字段为 YYYY-MM-DD
      data.tableData = (res.data?.list || []).map(item => {
        return {
          ...item,
          date: formatDate(item.date)
        }
      })
      data.total = res.data?.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const handleAdd = () => {
  data.form = {}
  data.formVisible = true
}

const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}

const add = () => {
  data.form.userId = data.user.id
  request.post('/medicalReports/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const update = () => {
  request.put('/medicalReports/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const save = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      data.form.id ? update() : add()
    }
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/medicalReports/delete/' + id).then(res => {
      if (res.code === '200') {
        ElMessage.success("删除成功")
        load()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}

const delBatch = () => {
  if (!data.ids.length) {
    ElMessage.warning("请选择数据")
    return
  }
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete("/medicalReports/delete/batch", {data: data.ids}).then(res => {
      if (res.code === '200') {
        ElMessage.success('操作成功')
        load()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}

const handleSelectionChange = (rows) => {
  data.ids = rows.map(v => v.id)
}

const reset = () => {
  data.date = null
  load()
}

// 处理文件上传
const handleFileUpload = (res, file) => {
  data.form.filePath = res.data
  data.form.fileName = file.raw.name
  ElMessage.success('文件上传成功')
}

// 文件上传前的钩子
const beforeFileUpload = (file) => {
  const fileSize = file.size / 1024 / 1024 < 10
  if (!fileSize) {
    ElMessage.error('上传文件大小不能超过 10MB!')
    return false
  }
  return true
}

load()
</script>

<style scoped>
/* 文件上传容器样式 */
.file-upload-container {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.file-uploader {
  margin-bottom: 10px;
}

.upload-tips {
  color: #999;
  font-size: 12px;
  margin-top: -8px;
}

/* 文件预览卡片样式 */
.file-preview-card {
  margin-top: 10px;
}

.file-preview {
  border: 1px solid #ebeef5;
  border-radius: 4px;
  padding: 12px;
}

.file-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.file-icon {
  font-size: 36px;
  color: #409EFF;
}

.file-details {
  display: flex;
  flex-direction: column;
}

.file-name {
  font-size: 14px;
  font-weight: 500;
  margin-bottom: 4px;
  word-break: break-all;
}

.view-link {
  font-size: 13px;
}

/* 对齐优化 */
.upload-form-item :deep(.el-form-item__content) {
  margin-left: 0 !important;
}

/* 表格中的日期列 */
.el-table .cell {
  white-space: nowrap;
}

/* 卡片样式 */
.card {
  background-color: #fff;
  border-radius: 4px;
  padding: 15px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

/* 弹窗按钮居中 */
.dialog-footer {
  display: flex;
  justify-content: center;
}
</style>