<template>
  <div>
    <!-- 查询条件区域 -->
    <div class="card" style="margin-bottom: 5px">
      <el-select v-model="queryParams.ageRange" placeholder="请选择年龄范围" style="width: 180px; margin-right: 10px">
        <el-option v-for="item in ageOptions" :key="item" :label="item" :value="item" />
      </el-select>
      <el-select v-model="queryParams.gender" placeholder="请选择性别" style="width: 120px; margin-right: 10px">
        <el-option v-for="item in genderOptions" :key="item.value" :label="item.label" :value="item.value" />
      </el-select>
      <el-input v-model.number="queryParams.height" placeholder="身高（厘米）" style="width: 120px; margin-right: 10px" />
      <el-input v-model.number="queryParams.weight" placeholder="体重（千克）" style="width: 120px; margin-right: 10px" />
      <el-button type="info" plain @click="load">查询</el-button>

      <el-select v-model="queryParams.ageRange" placeholder="请选择年龄范围" style="width: 180px; margin-right: 10px">
        <el-option v-for="item in ageOptions" :key="item" :label="item" :value="item" />
      </el-select>
      <el-select v-model="queryParams.gender" placeholder="请选择性别" style="width: 120px; margin-right: 10px">
        <el-option v-for="item in genderOptions" :key="item.value" :label="item.label" :value="item.value" />
      </el-select>
      <el-button type="info" plain @click="load2">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd">新增</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <!-- 表格展示区域 -->
    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="ageRange" label="年龄范围"></el-table-column>
        <el-table-column prop="gender" label="性别">
          <template #default="scope">
            {{ formatGender(scope.row.gender) }}
          </template>
        </el-table-column>
        <el-table-column prop="height" label="身高（厘米）"></el-table-column>
        <el-table-column prop="weight" label="体重（千克）"></el-table-column>
        <el-table-column prop="energy" label="热能（千卡）"></el-table-column>
        <el-table-column prop="protein" label="蛋白质（毫克）"></el-table-column>
        <el-table-column prop="vitaminA" label="维生素A（国际单位）"></el-table-column>
        <el-table-column prop="vitaminD" label="维生素D（国际单位）"></el-table-column>
        <el-table-column prop="vitaminE" label="维生素E（国际单位）"></el-table-column>
        <el-table-column prop="vitaminC" label="维生素C（毫克）"></el-table-column>
        <el-table-column prop="folicAcid" label="叶酸（微克）"></el-table-column>
        <el-table-column prop="niacin" label="烟酸（毫克）"></el-table-column>
        <el-table-column prop="vitaminB1" label="维生素B1（毫克）"></el-table-column>
        <el-table-column prop="vitaminB2" label="维生素B2（毫克）"></el-table-column>
        <el-table-column prop="vitaminB12" label="维生素B12（微克）"></el-table-column>
        <el-table-column prop="calcium" label="钙（毫克）"></el-table-column>
        <el-table-column prop="phosphorus" label="磷（毫克）"></el-table-column>
        <el-table-column prop="iodine" label="碘（微克）"></el-table-column>
        <el-table-column prop="iron" label="铁（毫克）"></el-table-column>
        <el-table-column prop="magnesium" label="镁（毫克）"></el-table-column>
        <el-table-column prop="zinc" label="锌（毫克）"></el-table-column>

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

    <!-- 新增/编辑对话框 -->
    <el-dialog title="每日营养标准信息" v-model="data.formVisible" width="30%" destroy-on-close>
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="120px" style="padding: 20px">
        <el-form-item prop="ageRange" label="年龄范围">
          <el-select v-model="data.form.ageRange" placeholder="请选择年龄范围" style="width: 100%">
            <el-option v-for="item in ageOptions" :key="item" :label="item" :value="item" />
          </el-select>
        </el-form-item>
        <el-form-item prop="gender" label="性别">
          <el-select v-model="data.form.gender" placeholder="请选择性别" style="width: 100%">
            <el-option v-for="item in genderOptions" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item prop="height" label="身高（厘米）">
          <el-input v-model="data.form.height" placeholder="请输入身高（厘米）"></el-input>
        </el-form-item>
        <el-form-item prop="weight" label="体重（千克）">
          <el-input v-model="data.form.weight" placeholder="请输入体重（千克）"></el-input>
        </el-form-item>
        <el-form-item prop="energy" label="热能（千卡）">
          <el-input v-model="data.form.energy" placeholder="请输入热能（千卡）"></el-input>
        </el-form-item>
        <el-form-item prop="protein" label="蛋白质（毫克）">
          <el-input v-model="data.form.protein" placeholder="请输入蛋白质（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="vitaminA" label="维生素A（国际单位）">
          <el-input v-model="data.form.vitaminA" placeholder="请输入维生素A（国际单位）"></el-input>
        </el-form-item>
        <el-form-item prop="vitaminD" label="维生素D（国际单位）">
          <el-input v-model="data.form.vitaminD" placeholder="请输入维生素D（国际单位）"></el-input>
        </el-form-item>
        <el-form-item prop="vitaminE" label="维生素E（国际单位）">
          <el-input v-model="data.form.vitaminE" placeholder="请输入维生素E（国际单位）"></el-input>
        </el-form-item>
        <el-form-item prop="vitaminC" label="维生素C（毫克）">
          <el-input v-model="data.form.vitaminC" placeholder="请输入维生素C（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="folicAcid" label="叶酸（微克）">
          <el-input v-model="data.form.folicAcid" placeholder="请输入叶酸（微克）"></el-input>
        </el-form-item>
        <el-form-item prop="niacin" label="烟酸（毫克）">
          <el-input v-model="data.form.niacin" placeholder="请输入烟酸（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="vitaminB1" label="维生素B1（毫克）">
          <el-input v-model="data.form.vitaminB1" placeholder="请输入维生素B1（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="vitaminB2" label="维生素B2（毫克）">
          <el-input v-model="data.form.vitaminB2" placeholder="请输入维生素B2（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="vitaminB12" label="维生素B12（微克）">
          <el-input v-model="data.form.vitaminB12" placeholder="请输入维生素B12（微克）"></el-input>
        </el-form-item>
        <el-form-item prop="calcium" label="钙（毫克）">
          <el-input v-model="data.form.calcium" placeholder="请输入钙（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="phosphorus" label="磷（毫克）">
          <el-input v-model="data.form.phosphorus" placeholder="请输入磷（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="iodine" label="碘（微克）">
          <el-input v-model="data.form.iodine" placeholder="请输入碘（微克）"></el-input>
        </el-form-item>
        <el-form-item prop="iron" label="铁（毫克）">
          <el-input v-model="data.form.iron" placeholder="请输入铁（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="magnesium" label="镁（毫克）">
          <el-input v-model="data.form.magnesium" placeholder="请输入镁（毫克）"></el-input>
        </el-form-item>
        <el-form-item prop="zinc" label="锌（毫克）">
          <el-input v-model="data.form.zinc" placeholder="请输入锌（毫克）"></el-input>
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
import {Delete, Edit} from "@element-plus/icons-vue";

// 年龄范围选项
const ageOptions = [
  '0.0~0.5', '0.5~1.0',
  '1~3', '4~6', '7~10',
  '11~14', '15~18', '19~22', '23~50', '51+',
];

// 性别选项
const genderOptions = [
  { value: 1, label: '男' },
  { value: 2, label: '女' },
  { value: 3, label: '孕妇' },
  { value: 4, label: '哺乳期' }
];

// 格式化性别显示
const formatGender = (gender) => {
  const option = genderOptions.find(item => item.value === gender);
  return option ? option.label : '未知';
};

// 数据状态
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  ids: [],
  rules: {
    ageRange: [
      { required: true, message: '请选择年龄范围', trigger: 'change' }
    ],
    gender: [
      { required: true, message: '请选择性别', trigger: 'change' }
    ],
    height: [
      { required: true, message: '请输入身高', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '身高必须为正整数', trigger: 'blur' }
    ],
    weight: [
      { required: true, message: '请输入体重', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '体重必须为正整数', trigger: 'blur' }
    ],
    energy: [
      { required: true, message: '请输入热能', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '热能必须为正整数', trigger: 'blur' }
    ],
    protein: [
      { required: true, message: '请输入蛋白质', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '蛋白质必须为正整数', trigger: 'blur' }
    ],
    vitaminA: [
      { required: true, message: '请输入维生素A', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '维生素A必须为正整数', trigger: 'blur' }
    ],
    vitaminD: [
      { required: true, message: '请输入维生素D', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '维生素D必须为正整数', trigger: 'blur' }
    ],
    vitaminE: [
      { required: true, message: '请输入维生素E', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '维生素E必须为正整数', trigger: 'blur' }
    ],
    vitaminC: [
      { required: true, message: '请输入维生素C', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '维生素C必须为正整数', trigger: 'blur' }
    ],
    folicAcid: [
      { required: true, message: '请输入叶酸', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '叶酸必须为正整数', trigger: 'blur' }
    ],
    niacin: [
      { required: true, message: '请输入烟酸', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '烟酸必须为正整数', trigger: 'blur' }
    ],
    vitaminB1: [
      { required: true, message: '请输入维生素B1', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '维生素B1必须为正整数', trigger: 'blur' }
    ],
    vitaminB2: [
      { required: true, message: '请输入维生素B2', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '维生素B2必须为正整数', trigger: 'blur' }
    ],
    vitaminB12: [
      { required: true, message: '请输入维生素B12', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '维生素B12必须为正整数', trigger: 'blur' }
    ],
    calcium: [
      { required: true, message: '请输入钙', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '钙必须为正整数', trigger: 'blur' }
    ],
    phosphorus: [
      { required: true, message: '请输入磷', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '磷必须为正整数', trigger: 'blur' }
    ],
    iodine: [
      { required: true, message: '请输入碘', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '碘必须为正整数', trigger: 'blur' }
    ],
    iron: [
      { required: true, message: '请输入铁', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '铁必须为正整数', trigger: 'blur' }
    ],
    magnesium: [
      { required: true, message: '请输入镁', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '镁必须为正整数', trigger: 'blur' }
    ],
    zinc: [
      { required: true, message: '请输入锌', trigger: 'blur' },
      { pattern: /^[1-9]\d*$/, message: '锌必须为正整数', trigger: 'blur' }
    ]
  }
});

// 查询参数
const queryParams = reactive({
  ageRange: '',
  gender: null,
  height: null,
  weight: null
});

const formRef = ref();

// 加载数据（根据条件查询）
const load = () => {
  // 转换查询参数，处理空值
  const params = {
    ageRange: queryParams.ageRange || undefined,
    gender: queryParams.gender,
    height: queryParams.height || undefined,
    weight: queryParams.weight || undefined
  };

  request.get('/dailyNutrientStandards/queryByCondition', { params })
      .then(res => {
        if (res.code === '200') {
          data.tableData = res.data || [];
          data.total = res.data?.length || 0;
        } else {
          ElMessage.error(res.msg);
        }
      })
      .catch(err => {
        console.error('查询失败', err);
        ElMessage.error('查询失败，请稍后重试');
      });
};

// 加载数据（根据条件查询）
const load2 = () => {
  // 转换查询参数，处理空值
  const params = {
    ageRange: queryParams.ageRange || undefined,
    gender: queryParams.gender,
  };

  request.get('/dailyNutrientStandards/queryByCondition2', { params })
      .then(res => {
        if (res.code === '200') {
          data.tableData = res.data || [];
          data.total = res.data?.length || 0;
        } else {
          ElMessage.error(res.msg);
        }
      })
      .catch(err => {
        console.error('查询失败', err);
        ElMessage.error('查询失败，请稍后重试');
      });
};

// 新增记录
const handleAdd = () => {
  data.form = {
    ageRange: ageOptions[0],  // 默认选择第一个年龄范围
    gender: 1,                // 默认选择男性
    height: null,
    weight: null,
    // 其他字段保持默认值
  };
  data.formVisible = true;
};

// 编辑记录
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row));
  data.formVisible = true;
};

// 保存新增记录
const add = () => {
  data.form.userId = data.user.id;
  request.post('/dailyNutrientStandards/add', data.form)
      .then(res => {
        if (res.code === '200') {
          ElMessage.success('新增成功');
          data.formVisible = false;
          load();
        } else {
          ElMessage.error(res.msg);
        }
      })
      .catch(err => {
        console.error('新增失败', err);
        ElMessage.error('新增失败，请稍后重试');
      });
};

// 更新记录
const update = () => {
  request.put('/dailyNutrientStandards/update', data.form)
      .then(res => {
        if (res.code === '200') {
          ElMessage.success('更新成功');
          data.formVisible = false;
          load();
        } else {
          ElMessage.error(res.msg);
        }
      })
      .catch(err => {
        console.error('更新失败', err);
        ElMessage.error('更新失败，请稍后重试');
      });
};

// 保存（新增或更新）
const save = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      data.form.id ? update() : add();
    }
  });
};

// 删除单条记录
const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' })
      .then(() => {
        request.delete(`/dailyNutrientStandards/delete/${id}`)
            .then(res => {
              if (res.code === '200') {
                ElMessage.success("删除成功");
                load();
              } else {
                ElMessage.error(res.msg);
              }
            })
            .catch(err => {
              console.error('删除失败', err);
              ElMessage.error('删除失败，请稍后重试');
            });
      })
      .catch(err => {
        console.error(err);
      });
};

// 批量删除
const delBatch = () => {
  if (!data.ids.length) {
    ElMessage.warning("请选择要删除的数据");
    return;
  }
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除选中的所有记录吗？', '批量删除确认', { type: 'warning' })
      .then(() => {
        request.delete("/dailyNutrientStandards/delete/batch", { data: data.ids })
            .then(res => {
              if (res.code === '200') {
                ElMessage.success('批量删除成功');
                load();
              } else {
                ElMessage.error(res.msg);
              }
            })
            .catch(err => {
              console.error('批量删除失败', err);
              ElMessage.error('批量删除失败，请稍后重试');
            });
      })
      .catch(err => {
        console.error(err);
      });
};

// 处理表格选择变化
const handleSelectionChange = (rows) => {
  data.ids = rows.map(v => v.id);
};

// 重置查询条件
const reset = () => {
  queryParams.ageRange = '';
  queryParams.gender = null;
  queryParams.height = null;
  queryParams.weight = null;
  load();
};

// 重置查询条件
const reset2 = () => {
  queryParams.ageRange = '';
  queryParams.gender = null;
  load2();
};

// 初始化加载
load();
</script>