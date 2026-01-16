<template>
  <div>
    <!-- 筛选区域 -->
    <div class="card" style="margin-bottom: 5px">
      <el-input
          style="width: 240px; margin-right: 10px"
          v-model="data.foodsName"
          placeholder="请输入食物名称查询"
      />
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
      <el-input
          v-model="data.nutrient"
          placeholder="请输入营养素名称查询"
          style="width: 200px; margin-right: 10px"
      />

      <el-button type="info" plain @click="loadByNutrient">按营养素查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="resetNutrient">重置</el-button>

    </div>

    <!-- 操作按钮区域 -->
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd" >新增</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <!-- 表格展示区域 -->
    <div class="card" style="margin-bottom: 5px">
      <el-table
          stripe
          :data="data.tableData"
          @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55" />
        <el-table-column prop="foodsName" label="食物名称"></el-table-column>
        <el-table-column prop="calorie" label="热量（kcal）">
          <template v-slot="scope">
            {{ scope.row.calorie }}kcal
          </template>
        </el-table-column>
        <el-table-column prop="protein" label="蛋白质（g）"></el-table-column>
        <el-table-column prop="fat" label="脂肪（g）"></el-table-column>
        <el-table-column prop="carbohydrate" label="碳水化合物（g）"></el-table-column>
        <el-table-column prop="vitaminA" label="维生素A国际单位（IU）"></el-table-column>
        <el-table-column prop="vitaminB1" label="维生素B1（mg）"></el-table-column>
        <el-table-column prop="vitaminB2" label="维生素B2（mg）"></el-table-column>
        <el-table-column prop="niacin" label="烟酸（mg）"></el-table-column>
        <el-table-column prop="vitaminC" label="维生素C（mg）"></el-table-column>
        <el-table-column prop="calcium" label="钙（mg）"></el-table-column>
        <el-table-column prop="iron" label="铁（mg）"></el-table-column>

        <!-- 操作列 -->
        <el-table-column label="操作" width="100" fixed="right">
          <template v-slot="scope">
            <el-button
                type="primary"
                circle
                :icon="Edit"
                @click="handleEdit(scope.row)"
            ></el-button>
            <el-button
                type="danger"
                circle
                :icon="Delete"
                @click="del(scope.row.id)"
            ></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 分页区域 -->
    <div class="card" v-if="data.total">
      <el-pagination
          @current-change="load"
          background
          layout="total, prev, pager, next"
          :page-size="data.pageSize"
          v-model:current-page="data.pageNum"
          :total="data.total"
      />
    </div>

    <!-- 弹窗表单区域 -->
    <el-dialog
        title="饮食营养记录信息"
        v-model="data.formVisible"
        width="30%"
        destroy-on-close
    >
      <el-form
          ref="formRef"
          :model="data.form"
          :rules="data.rules"
          label-width="120px"
          style="padding: 20px"
      >
        <el-form-item prop="foodsName" label="食物名称">
          <el-input v-model="data.form.foodsName" placeholder="请输入食物名称"></el-input>
        </el-form-item>
        <el-form-item prop="calorie" label="热量（kcal）">
          <el-input-number v-model="data.form.calorie" placeholder="请输入热量"></el-input-number>
        </el-form-item>
        <el-form-item prop="protein" label="蛋白质（g）">
          <el-input-number v-model="data.form.protein" placeholder="请输入蛋白质"></el-input-number>
        </el-form-item>
        <el-form-item prop="fat" label="脂肪（g）">
          <el-input-number v-model="data.form.fat" placeholder="请输入脂肪"></el-input-number>
        </el-form-item>
        <el-form-item prop="carbohydrate" label="碳水化合物（g）">
          <el-input-number v-model="data.form.carbohydrate" placeholder="请输入碳水化合物"></el-input-number>
        </el-form-item>
        <el-form-item prop="vitaminA" label="维生素A国际单位（IU）">
          <el-input-number v-model="data.form.vitaminA" placeholder="请输入维生素A"></el-input-number>
        </el-form-item>
        <el-form-item prop="vitaminB1" label="维生素B1（mg）">
          <el-input-number v-model="data.form.vitaminB1" placeholder="请输入维生素B1"></el-input-number>
        </el-form-item>
        <el-form-item prop="vitaminB2" label="维生素B2（mg）">
          <el-input-number v-model="data.form.vitaminB2" placeholder="请输入维生素B2"></el-input-number>
        </el-form-item>
        <el-form-item prop="niacin" label="烟酸（mg）">
          <el-input-number v-model="data.form.niacin" placeholder="请输入烟酸"></el-input-number>
        </el-form-item>
        <el-form-item prop="vitaminC" label="维生素C（mg）">
          <el-input-number v-model="data.form.vitaminC" placeholder="请输入维生素C"></el-input-number>
        </el-form-item>
        <el-form-item prop="calcium" label="钙（mg）">
          <el-input-number v-model="data.form.calcium" placeholder="请输入钙"></el-input-number>
        </el-form-item>
        <el-form-item prop="iron" label="铁（mg）">
          <el-input-number v-model="data.form.iron" placeholder="请输入铁"></el-input-number>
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

// 响应式数据中心
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  foodsName: null,
  nutrient: '', // 用于存储营养素名称输入框的值
  function: '',
  ids: [],
  rules: {
    foodsName: [
      { required: true, message: '请输入食物名称', trigger: 'blur' }
    ],
    calorie: [
      { required: true, message: '请输入热量', trigger: 'blur' }
    ],
    protein: [
      { required: true, message: '请输入蛋白质', trigger: 'blur' }
    ],
    fat: [
      { required: true, message: '请输入脂肪', trigger: 'blur' }
    ],
    carbohydrate: [
      { required: true, message: '请输入碳水化合物', trigger: 'blur' }
    ],
    vitaminA: [
      { required: true, message: '请输入维生素A', trigger: 'blur' }
    ],
    vitaminB1: [
      { required: true, message: '请输入维生素B1', trigger: 'blur' }
    ],
    vitaminB2: [
      { required: true, message: '请输入维生素B2', trigger: 'blur' }
    ],
    niacin: [
      { required: true, message: '请输入烟酸', trigger: 'blur' }
    ],
    vitaminC: [
      { required: true, message: '请输入维生素C', trigger: 'blur' }
    ],
    calcium: [
      { required: true, message: '请输入钙', trigger: 'blur' }
    ],
    iron: [
      { required: true, message: '请输入铁', trigger: 'blur' }
    ],
  }
})

// 营养素中文到英文的映射表
const nutrientMap = {
  '蛋白质': 'protein',
  '脂肪': 'fat',
  '碳水化合物': 'carbohydrate',
  '维生素A': 'vitamin_a',
  '维生素B1': 'vitamin_b1',
  '维生素B2': 'vitamin_b2',
  '烟酸': 'niacin',
  '维生素C': 'vitamin_c',
  '钙': 'calcium',
  '铁': 'iron',
}

const formRef = ref()

// 加载列表数据（按食物名称）
const load = () => {
  request.get('/eatingRecords/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      foodsName: data.foodsName,
      userId: data.user.role === 'USER' ? data.user.id : null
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

// 按营养素查询食物（关键修改：转换中文为英文后再请求）
const loadByNutrient = () => {
  if (!data.nutrient) {
    ElMessage.warning('请输入营养素名称')
    return
  }

  // 获取映射后的英文列名，若不存在则使用原始输入（可根据需求提示错误）
  const mappedNutrient = nutrientMap[data.nutrient] || ''
  if (!mappedNutrient) {
    ElMessage.warning('暂不支持该营养素查询')
    return
  }

  request.get('/eatingRecords/selectFoodsByNutrient', {
    params: {
      nutrient: mappedNutrient
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data || []
      data.total = data.tableData.length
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
  request.post('/eatingRecords/add', data.form).then(res => {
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
  request.put('/eatingRecords/update', data.form).then(res => {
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
  ElMessageBox.confirm(
      '删除后数据无法恢复，您确定删除吗？',
      '删除确认',
      { type: 'warning' }
  ).then(() => {
    request.delete('/eatingRecords/delete/' + id).then(res => {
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
  ElMessageBox.confirm(
      '删除后数据无法恢复，您确定删除吗？',
      '删除确认',
      { type: 'warning' }
  ).then(() => {
    request.delete("/eatingRecords/delete/batch", { data: data.ids }).then(res => {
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
  data.foodsName = null
  load()
}

const resetNutrient = () => {
  data.nutrient = ''
  loadByNutrient()
}

load()
</script>

<style scoped>
.card {
  padding: 10px;
  background: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.1);
}
.dialog-footer {
  text-align: right;
}
</style>