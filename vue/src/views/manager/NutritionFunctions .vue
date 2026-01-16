<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input
          style="width: 240px; margin-right: 10px"
          v-model="data.nutrientName"
          placeholder="请输入营养素名称查询"
      />
      <el-button type="info" plain @click="searchByNutrient">按营养素查询</el-button>

      <!-- 新增功能描述查询 -->
      <el-input
          style="width: 240px; margin-left: 10px; margin-right: 10px"
          v-model="data.functionDescription"
          placeholder="请输入作用描述查询"
      />
      <el-button type="info" plain @click="searchByFunctionDescription">按作用查询</el-button>

      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd">新增</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="nutrientName" label="营养素名称" width="200" />
        <el-table-column prop="functionDescription" label="作用描述" align="center" />

        <el-table-column label="操作" width="100" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" circle :icon="Edit" @click="handleEdit(scope.row)" ></el-button>
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <div class="card" v-if="data.total">
      <el-pagination
          @current-change="load"
          background
          layout="prev, pager, next"
          :page-size="data.pageSize"
          v-model:current-page="data.pageNum"
          :total="data.total"
      />
    </div>

    <el-dialog title="营养素作用信息" v-model="data.formVisible" width="30%" destroy-on-close>
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="120px" style="padding: 20px">
        <el-form-item prop="nutrientName" label="营养素名称">
          <el-input v-model="data.form.nutrientName" placeholder="请输入营养素名称"></el-input>
        </el-form-item>
        <el-form-item prop="functionDescription" label="作用描述">
          <el-input
              v-model="data.form.functionDescription"
              type="textarea"
              :rows="4"
              placeholder="请输入营养素作用描述"
          ></el-input>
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
import { reactive, ref } from "vue";
import request from "@/utils/request.js";
import { ElMessage, ElMessageBox } from "element-plus";
import { Delete, Edit } from "@element-plus/icons-vue";

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  nutrientName: null,        // 营养素名称查询条件
  functionDescription: null, // 功能描述查询条件
  ids: [],
  rules: {
    nutrientName: [
      { required: true, message: '请输入营养素名称', trigger: 'blur' }
    ],
    functionDescription: [
      { required: true, message: '请输入营养素作用描述', trigger: 'blur' }
    ],
  }
})

const formRef = ref()

const load = () => {
  request.get('/nutritionFunctions/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      nutrientName: data.nutrientName,
      functionDescription: data.functionDescription
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total || 0
    } else {
      ElMessage.error(res.msg)
    }
  })
}

// 按营养素名称查询
const searchByNutrient = () => {
  if (data.nutrientName) {
    request.get('/nutritionFunctions/selectByNutrientName', {
      params: {
        nutrientName: data.nutrientName
      }
    }).then(res => {
      if (res.code === '200') {
        data.tableData = res.data || []
        data.total = res.data?.length || 0
      } else {
        ElMessage.error(res.msg)
      }
    })
  } else {
    ElMessage.warning('请输入营养素名称')
  }
}

// 新增：按功能描述查询
const searchByFunctionDescription = () => {
  if (data.functionDescription) {
    request.get('/nutritionFunctions/selectByFunctionDescription', {
      params: {
        functionDescription: data.functionDescription
      }
    }).then(res => {
      if (res.code === '200') {
        data.tableData = res.data || []
        data.total = res.data?.length || 0
      } else {
        ElMessage.error(res.msg)
      }
    })
  } else {
    ElMessage.warning('请输入作用描述')
  }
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
  request.post('/nutritionFunctions/add', data.form).then(res => {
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
  request.put('/nutritionFunctions/update', data.form).then(res => {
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
    request.delete('/nutritionFunctions/delete/' + id).then(res => {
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
    request.delete("/nutritionFunctions/delete/batch", {data: data.ids}).then(res => {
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

// 重置所有查询条件并重新加载数据
const reset = () => {
  data.nutrientName = null
  data.functionDescription = null
  load()
}

// 页面加载时初始化数据
load()
</script>

<style scoped>
.card {
  margin-bottom: 10px;
  padding: 15px;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
</style>