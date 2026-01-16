<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input style="width: 240px; margin-right: 10px" v-model="data.nutrientName" placeholder="请输入营养素名称查询" />
      <el-button type="info" plain @click="searchByNutrient">按营养素查询</el-button>

      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd">新增</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="nutrientName" label="营养素名称"></el-table-column>
        <el-table-column label="皮肤管理">
          <template #default="scope">
            <el-checkbox :checked="scope.row.skinManagement" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="身材管理">
          <template #default="scope">
            <el-checkbox :checked="scope.row.bodyShapeManagement" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="精力/疲劳">
          <template #default="scope">
            <el-checkbox :checked="scope.row.energyFatigue" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="睡眠">
          <template #default="scope">
            <el-checkbox :checked="scope.row.sleepQuality" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="免疫力">
          <template #default="scope">
            <el-checkbox :checked="scope.row.immunity" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="胃肠道功能">
          <template #default="scope">
            <el-checkbox :checked="scope.row.gastrointestinalFunction" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="脑力/注意力">
          <template #default="scope">
            <el-checkbox :checked="scope.row.brainAttention" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="情绪/压力">
          <template #default="scope">
            <el-checkbox :checked="scope.row.emotionStress" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="眼睛/视力">
          <template #default="scope">
            <el-checkbox :checked="scope.row.eyeVision" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="运动恢复">
          <template #default="scope">
            <el-checkbox :checked="scope.row.exerciseRecovery" disabled></el-checkbox>
          </template>
        </el-table-column>
        <el-table-column label="骨骼关节">
          <template #default="scope">
            <el-checkbox :checked="scope.row.boneJoint" disabled></el-checkbox>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="100" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" circle :icon="Edit" @click="handleEdit(scope.row)"></el-button>
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="营养素功能信息" v-model="data.formVisible" width="30%" destroy-on-close>
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="120px" style="padding: 20px">
        <el-form-item prop="nutrientName" label="营养素名称">
          <el-input v-model="data.form.nutrientName" placeholder="请输入营养素名称" required></el-input>
        </el-form-item>
        <el-form-item prop="skinManagement" label="皮肤管理">
          <el-checkbox v-model="data.form.skinManagement">对皮肤管理有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="bodyShapeManagement" label="身材管理">
          <el-checkbox v-model="data.form.bodyShapeManagement">对身材管理有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="energyFatigue" label="精力/疲劳">
          <el-checkbox v-model="data.form.energyFatigue">对缓解疲劳有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="sleepQuality" label="睡眠">
          <el-checkbox v-model="data.form.sleepQuality">对提高睡眠质量有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="immunity" label="免疫力">
          <el-checkbox v-model="data.form.immunity">对提升免疫力有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="gastrointestinalFunction" label="胃肠道功能">
          <el-checkbox v-model="data.form.gastrointestinalFunction">对肠胃道功能有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="brainAttention" label="脑力/注意力">
          <el-checkbox v-model="data.form.brainAttention">对提升脑力/注意力有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="emotionStress" label="情绪/压力">
          <el-checkbox v-model="data.form.emotionStress">对改善情绪/压力有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="eyeVision" label="眼睛/视力">
          <el-checkbox v-model="data.form.eyeVision">对眼睛/视力有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="exerciseRecovery" label="运动恢复">
          <el-checkbox v-model="data.form.exerciseRecovery">对运动恢复有用</el-checkbox>
        </el-form-item>
        <el-form-item prop="boneJoint" label="骨骼关节">
          <el-checkbox v-model="data.form.boneJoint">对骨骼关节有用</el-checkbox>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisible = false">取消</el-button>
          <el-button type="primary" @click="save">确定</el-button>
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
  form: {
    skinManagement: false,
    bodyShapeManagement: false,
    energyFatigue: false,
    sleepQuality: false,
    immunity: false,
    gastrointestinalFunction: false,
    brainAttention: false,
    emotionStress: false,
    eyeVision: false,
    exerciseRecovery: false,
    boneJoint: false
  },
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  nutrientName: null,
  functionGoal: null,
  ids: [],
  rules: {
    nutrientName: [
      { required: true, message: '请输入营养素名称', trigger: 'blur' }
    ],
  }
})

const formRef = ref()

// 按营养素查询
const searchByNutrient = () => {
  if (data.nutrientName) {
    request.get('/nutritionRecords/selectByNutrientName', {
      params: {
        nutrientName: data.nutrientName
      }
    }).then(res => {
      if (res.code === '200') {
        data.tableData = res.data || []
        data.total = res.data.length
      } else {
        ElMessage.error(res.msg)
      }
    })
  } else {
    ElMessage.warning('请输入营养素名称')
  }
}

// 按功能目标查询
const searchByFunction = () => {
  if (data.functionGoal) {
    request.get('/nutritionRecords/selectByFunctionGoal', {
      params: {
        functionGoal: data.functionGoal
      }
    }).then(res => {
      if (res.code === '200') {
        data.tableData = res.data || []
        data.total = res.data.length
      } else {
        ElMessage.error(res.msg)
      }
    })
  } else {
    ElMessage.warning('请输入功能目标')
  }
}

const load = () => {
  // 保留原有加载逻辑，用于初始加载和分页
  request.get('/nutritionRecords/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      userId: data.user.role === 'USER' ? data.user.id : null,
      nutrientName: data.nutrientName,
      functionGoal: data.functionGoal
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const handleAdd = () => {
  data.form = {
    skinManagement: false,
    bodyShapeManagement: false,
    energyFatigue: false,
    sleepQuality: false,
    immunity: false,
    gastrointestinalFunction: false,
    brainAttention: false,
    emotionStress: false,
    eyeVision: false,
    exerciseRecovery: false,
    boneJoint: false
  }
  data.formVisible = true
}

const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}

const add = () => {
  data.form.userId = data.user.id
  request.post('/nutritionRecords/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('添加成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const update = () => {
  request.put('/nutritionRecords/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('更新成功')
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
    request.delete('/nutritionRecords/delete/' + id).then(res => {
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
    request.delete("/nutritionRecords/delete/batch", { data: data.ids }).then(res => {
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
  data.nutrientName = null
  data.functionGoal = null
  load()
}

// 初始加载
load()
</script>