<template>
  <div>
    <!-- 统计区域 -->
    <div class="statistics-section">
      <div class="card statistics-card">
        <div class="statistics-header">
          <el-button type="info" plain @click="loadWeeklyStatistics">周统计</el-button>
          <el-button type="info" plain @click="loadMonthlyStatistics">月统计</el-button>
        </div>

        <div v-if="data.statisticsVisible" class="statistics-content">
          <div class="statistics-chart">
            <div ref="chart" style="width: 100%; height: 300px;"></div>
          </div>

          <div class="statistics-summary">
            <h3>{{ data.statisticsType === 'weekly' ? '周统计结果' : '月统计结果' }}</h3>
            <div class="summary-item">
              <div class="summary-icon" style="background-color: #36a2eb;">
                <i class="el-icon-time"></i>
              </div>
              <div>
                <div class="summary-label">总运动时长</div>
                <div class="summary-value">{{ data.statistics.totalDuring || 0 }} 分钟</div>
              </div>
            </div>

            <div class="summary-item">
              <div class="summary-icon" style="background-color: #ff6384;">
                <i class="el-icon-place"></i>
              </div>
              <div>
                <div class="summary-label">总运动距离</div>
                <div class="summary-value">{{ (data.statistics.totalDistance || 0).toFixed(2) }} km</div>
              </div>
            </div>

            <div class="summary-item">
              <div class="summary-icon" style="background-color: #4bc0c0;">
                <i class="el-icon-fire"></i>
              </div>
              <div>
                <div class="summary-label">总卡路里消耗</div>
                <div class="summary-value">{{ (data.statistics.totalCalorie || 0).toFixed(2) }} kcal</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 查询和操作区域 -->
    <div class="card operation-section">
      <div class="filter-group">
        <el-date-picker
            v-model="data.date"
            type="date"
            placeholder="请选择日期查询"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 240px; margin-right: 10px"
        />
        <el-button type="primary" @click="load">查询</el-button>
        <el-button @click="reset">重置</el-button>
      </div>

      <div class="action-buttons">
        <el-button type="success" @click="handleAdd">
          <i class="el-icon-plus"></i> 新增记录
        </el-button>
        <el-button type="danger" @click="delBatch">
          <i class="el-icon-delete"></i> 批量删除
        </el-button>
      </div>
    </div>

    <!-- 数据表格区域 -->
    <div class="card data-section">
      <el-table
          stripe
          :data="data.tableData"
          @selection-change="handleSelectionChange"
          style="width: 100%"
      >
        <el-table-column type="selection" />
        <el-table-column prop="userName" label="用户名称" v-if="data.user.role==='ADMIN'">
          <template v-slot="scope">
            {{ scope.row.userName || '--' }}
          </template>
        </el-table-column>
        <el-table-column prop="type" label="运动类型">
          <template v-slot="scope">
            <el-tag :type="getSportTypeTag(scope.row.type)">
              {{ scope.row.type || '--' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="during" label="运动时长">
          <template v-slot="scope">
            <div class="progress-container">
              <div class="progress-bar" :style="{ width: getProgressWidth(scope.row.during) + '%' }"></div>
              <span>{{ scope.row.during || 0 }}分钟</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="distance" label="运动距离">
          <template v-slot="scope">
            <div class="distance-display">
              <i class="el-icon-place"></i>
              <span>{{ scope.row.distance || 0 }}km</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="calorie" label="卡路里">
          <template v-slot="scope">
            <div class="calorie-display">
              <i class="el-icon-fire"></i>
              <span>{{ scope.row.calorie || 0 }}kcal</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="date" label="记录日期">
          <template v-slot="scope">
            {{ scope.row.date || '--' }}
          </template>
        </el-table-column>

        <el-table-column label="操作" width="120" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" circle :icon="Edit" @click="handleEdit(scope.row)" size="small"></el-button>
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)" size="small"></el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页区域：修改为左下角 -->
      <div class="pagination-section" v-if="data.total">
        <el-pagination
            @current-change="load"
            background
            layout="total, prev, pager, next"
            :page-size="data.pageSize"
            v-model:current-page="data.pageNum"
            :total="data.total"
            class="left-pagination"
        />
      </div>
    </div>

    <!-- 表单弹窗 -->
    <el-dialog
        :title="data.form.id ? '编辑运动记录' : '新增运动记录'"
        v-model="data.formVisible"
        width="450px"
        destroy-on-close
    >
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="120px">
        <el-form-item prop="type" label="运动类型">
          <el-select v-model="data.form.type" placeholder="请选择运动类型" style="width: 100%">
            <el-option
                v-for="item in ['游泳', '跑步', '快走', '健身', '爬山']"
                :key="item"
                :value="item"
                :label="item"
            >
              <span style="float: left">{{ item }}</span>
              <span style="float: right; color: var(--el-text-color-secondary);">
                <i :class="getSportTypeIcon(item)" style="margin-right: 5px"></i>
              </span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="during" label="运动时长(分钟)">
          <el-input-number
              v-model="data.form.during"
              placeholder="请输入运动时长"
              :min="1"
              :max="600"
              style="width: 100%"
          />
        </el-form-item>
        <el-form-item prop="distance" label="运动距离(km)">
          <el-input-number
              v-model="data.form.distance"
              placeholder="请输入运动距离"
              :min="0.1"
              :step="0.1"
              :precision="1"
              style="width: 100%"
          />
        </el-form-item>
        <el-form-item prop="calorie" label="卡路里(kcal)">
          <el-input-number
              v-model="data.form.calorie"
              placeholder="请输入卡路里"
              :min="1"
              :step="10"
              style="width: 100%"
          />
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
import { reactive, ref, nextTick, onMounted } from "vue";
import request from "@/utils/request.js";
import { ElMessage, ElMessageBox } from "element-plus";
import { Delete, Edit } from "@element-plus/icons-vue";
import * as echarts from 'echarts';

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
  statisticsVisible: false,
  statisticsType: null,
  statistics: {},
  rules: {
    type: [
      { required: true, message: '请选择运动类型', trigger: 'change' }
    ],
    during: [
      { required: true, message: '请输入运动时长', trigger: 'blur' }
    ],
    distance: [
      { required: true, message: '请输入运动距离', trigger: 'blur' }
    ],
    calorie: [
      { required: true, message: '请输入消耗的卡路里', trigger: 'blur' }
    ],
  }
});

const formRef = ref();
const chart = ref(null);
let chartInstance = null;

const initChart = () => {
  if (!chart.value) return;
  if (chartInstance) chartInstance.dispose();

  chartInstance = echarts.init(chart.value);

  const option = {
    title: { text: '运动数据统计', left: 'center' },
    tooltip: {
      trigger: 'axis',
      formatter: (params) => `${params[0].seriesName}: ${params[0].value} ${params[0].axisValue}`
    },
    legend: { data: ['总运动时长', '总运动距离', '总卡路里消耗'], bottom: 10 },
    grid: { left: '3%', right: '4%', bottom: '15%', containLabel: true },
    xAxis: { type: 'category', data: ['分钟', '公里', '千卡'] },
    yAxis: { type: 'value' },
    series: [
      {
        name: '总运动时长',
        type: 'bar',
        data: [0, 0, 0],
        itemStyle: { color: '#36a2eb' }
      },
      {
        name: '总运动距离',
        type: 'bar',
        data: [0, 0, 0],
        itemStyle: { color: '#ff6384' }
      },
      {
        name: '总卡路里消耗',
        type: 'bar',
        data: [0, 0, 0],
        itemStyle: { color: '#4bc0c0' }
      }
    ]
  };

  chartInstance.setOption(option);
};

const updateChart = (stats) => {
  if (!chartInstance) return;

  const option = {
    series: [
      { data: [stats.totalDuring || 0, 0, 0] },
      { data: [0, stats.totalDistance || 0, 0] },
      { data: [0, 0, stats.totalCalorie || 0] }
    ]
  };

  chartInstance.setOption(option);
};

// 获取运动类型对应的标签类型
const getSportTypeTag = (type) => {
  const types = {
    '游泳': 'primary',
    '跑步': 'success',
    '快走': 'info',
    '健身': 'warning',
    '爬山': 'danger'
  };
  return types[type] || '';
};

// 获取运动类型对应的图标
const getSportTypeIcon = (type) => {
  const icons = {
    '游泳': 'el-icon-swimming',
    '跑步': 'el-icon-running',
    '快走': 'el-icon-walking',
    '健身': 'el-icon-dumbbell',
    '爬山': 'el-icon-mountain'
  };
  return icons[type] || 'el-icon-star';
};

// 获取进度条宽度
const getProgressWidth = (during) => {
  return Math.min(100, during / 2);
};

const load = () => {
  request.get('/sportsRecords/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      date: data.date,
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
};

const handleAdd = () => {
  data.form = {}
  data.formVisible = true
};

const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
};

const add = () => {
  data.form.userId = data.user.id
  request.post('/sportsRecords/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()

      // 如果有统计显示，刷新统计
      if (data.statisticsVisible) {
        if (data.statisticsType === 'weekly') {
          loadWeeklyStatistics();
        } else {
          loadMonthlyStatistics();
        }
      }
    } else {
      ElMessage.error(res.msg)
    }
  })
};

const update = () => {
  request.put('/sportsRecords/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()

      // 如果有统计显示，刷新统计
      if (data.statisticsVisible) {
        if (data.statisticsType === 'weekly') {
          loadWeeklyStatistics();
        } else {
          loadMonthlyStatistics();
        }
      }
    } else {
      ElMessage.error(res.msg)
    }
  })
};

const save = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      data.form.id ? update() : add()
    }
  })
};

const loadWeeklyStatistics = () => {
  request.get('/sportsRecords/weeklyStatistics', {
    params: {
      userId: data.user.id
    }
  }).then(res => {
    if (res.code === '200') {
      data.statistics = res.data || {
        totalDuring: 0,
        totalDistance: 0,
        totalCalorie: 0
      };
      data.statisticsType = 'weekly';
      data.statisticsVisible = true;

      // 更新图表
      nextTick(() => {
        initChart();
        updateChart(data.statistics);
      });
    } else {
      ElMessage.error(res.msg);
    }
  })
};

const loadMonthlyStatistics = () => {
  request.get('/sportsRecords/monthlyStatistics', {
    params: {
      userId: data.user.id
    }
  }).then(res => {
    if (res.code === '200') {
      data.statistics = res.data || {
        totalDuring: 0,
        totalDistance: 0,
        totalCalorie: 0
      };
      data.statisticsType = 'monthly';
      data.statisticsVisible = true;

      // 更新图表
      nextTick(() => {
        initChart();
        updateChart(data.statistics);
      });
    } else {
      ElMessage.error(res.msg);
    }
  })
};

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/sportsRecords/delete/' + id).then(res => {
      if (res.code === '200') {
        ElMessage.success("删除成功")
        load()

        // 如果有统计显示，刷新统计
        if (data.statisticsVisible) {
          if (data.statisticsType === 'weekly') {
            loadWeeklyStatistics();
          } else {
            loadMonthlyStatistics();
          }
        }
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
};

const delBatch = () => {
  if (!data.ids.length) {
    ElMessage.warning("请选择数据")
    return
  }
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete("/sportsRecords/delete/batch", {data: data.ids}).then(res => {
      if (res.code === '200') {
        ElMessage.success('操作成功')
        load()

        // 如果有统计显示，刷新统计
        if (data.statisticsVisible) {
          if (data.statisticsType === 'weekly') {
            loadWeeklyStatistics();
          } else {
            loadMonthlyStatistics();
          }
        }
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
};

const handleSelectionChange = (rows) => {
  data.ids = rows.map(v => v.id)
};

const reset = () => {
  data.date = null
  load()
};

onMounted(() => {
  load();
  initChart();
});
</script>

<style scoped>
.card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.statistics-section {
  margin-bottom: 20px;
}

.statistics-card {
  background: linear-gradient(135deg, #f5f7fa 0%, #e4edf5 100%);
}

.statistics-header {
  display: flex;
  gap: 10px;
  margin-bottom: 15px;
}

.statistics-content {
  display: flex;
  gap: 20px;
}

.statistics-chart {
  flex: 1;
  background: white;
  border-radius: 8px;
  padding: 15px;
}

.statistics-summary {
  width: 300px;
  background: white;
  border-radius: 8px;
  padding: 20px;
}

.summary-item {
  display: flex;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px solid #eee;
}

.summary-item:last-child {
  border-bottom: none;
}

.summary-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  color: white;
  font-size: 18px;
}

.summary-label {
  font-size: 14px;
  color: #666;
}

.summary-value {
  font-size: 18px;
  font-weight: bold;
  color: #333;
}

.operation-section {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 15px;
}

.filter-group {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 10px;
}

.action-buttons {
  display: flex;
  gap: 10px;
}

.data-section {
  overflow: hidden;
}

/* 修改分页样式 */
.pagination-section {
  margin-top: 20px;
  display: flex;
  justify-content: flex-start; /* 改为左对齐 */
}

.progress-container {
  position: relative;
  height: 24px;
  background: #f0f0f0;
  border-radius: 4px;
  overflow: hidden;
}

.progress-bar {
  position: absolute;
  height: 100%;
  background: linear-gradient(90deg, #36a2eb, #4bc0c0);
  border-radius: 4px;
  transition: width 0.5s ease;
}

.progress-container span {
  position: relative;
  z-index: 1;
  padding: 0 8px;
  line-height: 24px;
  color: #333;
}

.distance-display, .calorie-display {
  display: flex;
  align-items: center;
  gap: 5px;
}

.distance-display i {
  color: #ff6384;
}

.calorie-display i {
  color: #ff9f40;
}

/* 确保表格占据整行 */
.el-table {
  width: 100% !important;
}

/* 响应式调整 */
@media (max-width: 992px) {
  .statistics-content {
    flex-direction: column;
  }

  .statistics-summary {
    width: 100%;
    margin-top: 20px;
  }

  .operation-section {
    flex-direction: column;
    align-items: flex-start;
  }

  .filter-group {
    width: 100%;
  }
}
</style>