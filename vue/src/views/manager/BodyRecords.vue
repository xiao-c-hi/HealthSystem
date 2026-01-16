<template>
  <div>
    <!-- 统计对比区域 -->
    <div class="card statistics-section">
      <div class="card-header">
        <h3>身体指标对比</h3>
      </div>
      <div class="filter-group">
        <el-date-picker
            v-model="data.startDate1"
            type="date"
            placeholder="请选择第一个日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 240px; margin-right: 10px"
        />
        <el-date-picker
            v-model="data.startDate2"
            type="date"
            placeholder="请选择第二个日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 240px; margin-right: 10px"
        />
        <el-button type="primary" @click="compareData">对比</el-button>
      </div>

      <!-- 对比结果图表 -->
      <div v-if="data.comparisonResult" class="statistics-chart">
        <div ref="chart" style="width: 100%; height: 300px;"></div>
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
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange" style="width: 100%">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="userName" label="用户名称" v-if="data.user.role==='ADMIN'">
          <template v-slot="scope">
            {{ scope.row.userName || '--' }}
          </template>
        </el-table-column>
        <el-table-column prop="height" label="身高(cm)" />
        <el-table-column prop="weight" label="体重(kg)" />
        <el-table-column prop="bodyWater" label="身体总水分(%)" />
        <el-table-column prop="protein" label="蛋白质(%)" />
        <el-table-column prop="fat" label="脂肪(kg)" />
        <el-table-column prop="muscle" label="肌肉(kg)" />
        <el-table-column prop="basalMetabolism" label="基础代谢率(kcal)" />
        <el-table-column prop="visceralFat" label="内脏脂肪等级" />
        <el-table-column prop="derivedData" label="体脂率" />
        <el-table-column prop="bmi" label="BMI" />
        <el-table-column prop="bodyScore" label="身体分数" />
        <el-table-column prop="recordDate" label="记录日期" />

        <el-table-column label="操作" width="100" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" circle :icon="Edit" @click="handleEdit(scope.row)" size="small" />
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)" size="small" />
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页区域 -->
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
        :title="data.form.id ? '编辑身体指标' : '新增身体指标'"
        v-model="data.formVisible"
        width="450px"
        destroy-on-close
    >
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="120px">
        <el-form-item prop="height" label="身高(cm)">
          <el-input v-model="data.form.height" placeholder="请输入身高(cm)" />
        </el-form-item>
        <el-form-item prop="weight" label="体重(kg)">
          <el-input v-model="data.form.weight" placeholder="请输入体重(kg)" />
        </el-form-item>
        <el-form-item prop="bodyWater" label="身体总水分(%)">
          <el-input v-model="data.form.bodyWater" placeholder="请输入身体总水分(%)" />
        </el-form-item>
        <el-form-item prop="protein" label="蛋白质(%)">
          <el-input v-model="data.form.protein" placeholder="请输入蛋白质(%)" />
        </el-form-item>
        <el-form-item prop="fat" label="脂肪(kg)">
          <el-input v-model="data.form.fat" placeholder="请输入脂肪(kg)" />
        </el-form-item>
        <el-form-item prop="muscle" label="肌肉(kg)">
          <el-input v-model="data.form.muscle" placeholder="请输入肌肉(kg)" />
        </el-form-item>
        <el-form-item prop="basalMetabolism" label="基础代谢率(kcal)">
          <el-input v-model="data.form.basalMetabolism" placeholder="请输入基础代谢率(kcal)" />
        </el-form-item>
        <el-form-item prop="visceralFat" label="内脏脂肪等级">
          <el-input v-model="data.form.visceralFat" placeholder="请输入内脏脂肪等级" />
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
import { reactive, ref, nextTick, onMounted } from "vue";
import request from "@/utils/request.js";
import { ElMessage, ElMessageBox } from "element-plus";
import { Delete, Edit } from "@element-plus/icons-vue";
import * as echarts from "echarts";

const data = reactive({
  user: JSON.parse(localStorage.getItem("xm-user") || "{}"),
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  date: null,
  ids: [],
  startDate1: null,
  startDate2: null,
  comparisonResult: null,
  rules: {
    height: [{ required: true, message: "请输入身高", trigger: "blur" }],
    weight: [{ required: true, message: "请输入体重", trigger: "blur" }],
    bodyWater: [{ required: true, message: "请输入身体总水分", trigger: "blur" }],
    protein: [{ required: true, message: "请输入蛋白质", trigger: "blur" }],
    fat: [{ required: true, message: "请输入脂肪", trigger: "blur" }],
    muscle: [{ required: true, message: "请输入肌肉", trigger: "blur" }],
    basalMetabolism: [{ required: true, message: "请输入基础代谢率", trigger: "blur" }],
    visceralFat: [{ required: true, message: "请输入内脏脂肪等级", trigger: "blur" }],
  },
});

const formRef = ref();
const chart = ref(null);
let chartInstance = null;

// 指标英文到中文的映射
const metricMap = {
  height: "身高",
  weight: "体重",
  bodyWater: "身体总水分",
  protein: "蛋白质",
  fat: "脂肪",
  muscle: "肌肉",
  basalMetabolism: "基础代谢率",
  visceralFat: "内脏脂肪等级",
};

// 初始化图表
const initChart = () => {
  if (!chart.value) return;
  if (chartInstance) chartInstance.dispose();

  chartInstance = echarts.init(chart.value);

  const option = {
    backgroundColor: "#fff",
    tooltip: {
      trigger: "axis",
      axisPointer: {
        type: "cross",
        crossStyle: {
          color: "#999",
        },
      },
      formatter: function (params) {
        let result = `<div style="font-weight:bold">${params[0].name}</div>`;
        params.forEach((item) => {
          result += `<div>${item.seriesName}: ${item.value}${
              item.seriesIndex === 1 ? "%" : ""
          }</div>`;
        });
        return result;
      },
    },
    legend: {
      data: ["差值", "变化百分比"],
      type: "scroll",
      pageButtonItemGap: 5,
      pageButtonPosition: "end",
      textStyle: {
        color: "#333",
      },
    },
    grid: {
      left: "3%",
      right: "4%",
      bottom: "15%",
      containLabel: true,
    },
    xAxis: {
      type: "category",
      axisTick: {
        alignWithLabel: true,
      },
      axisLabel: {
        color: "#666",
        interval: 0,
        rotate: 45, // 旋转45度避免标签重叠
        fontSize: 12,
      },
      axisLine: {
        lineStyle: {
          color: "#999",
        },
      },
    },
    yAxis: [
      {
        type: "value",
        name: "差值",
        nameLocation: "middle",
        nameGap: 30,
        min: function (value) {
          return Math.min(0, value.min * 1.1); // 确保负值能显示
        },
        max: function (value) {
          return value.max * 1.1;
        },
        axisLabel: {
          color: "#666",
          formatter: "{value}",
        },
        axisLine: {
          lineStyle: {
            color: "#999",
          },
        },
        splitLine: {
          lineStyle: {
            color: "#eee",
          },
        },
      },
      {
        type: "value",
        name: "变化百分比 (%)",
        nameLocation: "middle",
        nameGap: 30,
        min: function (value) {
          return Math.min(0, value.min * 1.1);
        },
        max: function (value) {
          return value.max * 1.1;
        },
        axisLabel: {
          color: "#666",
          formatter: "{value}%",
        },
        axisLine: {
          lineStyle: {
            color: "#999",
          },
        },
        splitLine: {
          show: false,
        },
      },
    ],
    series: [
      {
        name: "差值",
        type: "bar",
        barWidth: "30%",
        itemStyle: {
          color: "#409EFF",
          borderRadius: [4, 4, 0, 0],
        },
        label: {
          show: true,
          position: "top",
          formatter: "{c}",
        },
      },
      {
        name: "变化百分比",
        type: "line",
        yAxisIndex: 1,
        symbol: "circle",
        symbolSize: 8,
        itemStyle: {
          color: "#E6A23C",
        },
        lineStyle: {
          width: 2,
          color: "#E6A23C",
        },
        label: {
          show: true,
          position: "top",
          formatter: "{c}%",
        },
      },
    ],
  };

  chartInstance.setOption(option);
  window.addEventListener("resize", () => {
    chartInstance.resize();
  });
};

// 更新图表数据
const updateChart = (comparisonResult) => {
  if (!chartInstance) return;

  const xData = Object.keys(comparisonResult).map((key) => metricMap[key] || key);
  const diffData = Object.values(comparisonResult).map(
      (item) => item.difference.toFixed(2)
  );
  const percentData = Object.values(comparisonResult).map(
      (item) => item.percentageChange.toFixed(2)
  );

  const option = {
    xAxis: {
      data: xData,
    },
    series: [
      {
        data: diffData,
      },
      {
        data: percentData,
      },
    ],
  };

  chartInstance.setOption(option);
};

// 加载表格数据
const load = () => {
  request
      .get("/bodyRecords/selectPage", {
        params: {
          pageNum: data.pageNum,
          pageSize: data.pageSize,
          recordDate: data.date,
          userId: data.user.role === "USER" ? data.user.id : null,
        },
      })
      .then((res) => {
        if (res.code === "200") {
          data.tableData = res.data?.list || [];
          data.total = res.data?.total;
        } else {
          ElMessage.error(res.msg);
        }
      });
};

// 新增记录
const handleAdd = () => {
  data.form = {};
  data.formVisible = true;
};

// 编辑记录
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row));
  data.formVisible = true;
};

// 新增数据
const add = () => {
  data.form.userId = data.user.id;
  request
      .post("/bodyRecords/add", data.form)
      .then((res) => {
        if (res.code === "200") {
          ElMessage.success("操作成功");
          data.formVisible = false;
          load();
        } else {
          ElMessage.error(res.msg);
        }
      });
};

// 更新数据
const update = () => {
  request
      .put("/bodyRecords/uprecordDate", data.form)
      .then((res) => {
        if (res.code === "200") {
          ElMessage.success("操作成功");
          data.formVisible = false;
          load();
        } else {
          ElMessage.error(res.msg);
        }
      });
};

// 保存表单
const save = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      data.form.id ? update() : add();
    }
  });
};

// 对比两个日期的数据
const compareData = () => {
  if (!data.startDate1 || !data.startDate2) {
    ElMessage.warning("请选择两个日期进行对比");
    return;
  }

  const params1 = { recordDate: data.startDate1 };
  const params2 = { recordDate: data.startDate2 };

  Promise.all([
    request.get("/bodyRecords/selectPage", { params: params1 }),
    request.get("/bodyRecords/selectPage", { params: params2 }),
  ]).then(([res1, res2]) => {
    if (res1.code === "200" && res2.code === "200") {
      const data1 = res1.data?.list[0] || {};
      const data2 = res2.data?.list[0] || {};

      // 计算差值和变化百分比
      const comparisonResult = calculateDifferences(data1, data2);
      data.comparisonResult = comparisonResult;

      // 渲染图表
      nextTick(() => {
        initChart();
        updateChart(comparisonResult);
      });
    } else {
      ElMessage.error("获取数据失败");
    }
  }).catch((err) => {
    console.error(err);
    ElMessage.error("请求出错");
  });
};

// 计算两个日期数据的差值和变化百分比
const calculateDifferences = (data1, data2) => {
  const result = {};
  const metrics = [
    "height",
    "weight",
    "bodyWater",
    "protein",
    "fat",
    "muscle",
    "basalMetabolism",
    "visceralFat",
  ];

  metrics.forEach((metric) => {
    const value1 = parseFloat(data1[metric]) || 0;
    const value2 = parseFloat(data2[metric]) || 0;
    const difference = value2 - value1;
    const percentageChange = value1 !== 0 ? (difference / value1) * 100 : 0;

    result[metric] = { difference, percentageChange };
  });

  return result;
};

// 删除单条记录
const del = (id) => {
  ElMessageBox.confirm(
      "删除后数据无法恢复，您确定删除吗？",
      "删除确认",
      { type: "warning" }
  )
      .then(() => {
        request
            .delete(`/bodyRecords/delete/${id}`)
            .then((res) => {
              if (res.code === "200") {
                ElMessage.success("删除成功");
                load();
              } else {
                ElMessage.error(res.msg);
              }
            });
      })
      .catch((err) => {
        console.error(err);
      });
};

// 批量删除记录
const delBatch = () => {
  if (!data.ids.length) {
    ElMessage.warning("请选择数据");
    return;
  }
  ElMessageBox.confirm(
      "删除后数据无法恢复，您确定删除吗？",
      "删除确认",
      { type: "warning" }
  )
      .then(() => {
        request
            .delete("/bodyRecords/delete/batch", { data: data.ids })
            .then((res) => {
              if (res.code === "200") {
                ElMessage.success("操作成功");
                load();
              } else {
                ElMessage.error(res.msg);
              }
            });
      })
      .catch((err) => {
        console.error(err);
      });
};

// 处理选择变化
const handleSelectionChange = (rows) => {
  data.ids = rows.map((v) => v.id);
};

// 重置查询条件
const reset = () => {
  data.date = null;
  load();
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

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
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

.pagination-section {
  margin-top: 20px;
  display: flex;
  justify-content: flex-start;
}

/* 响应式调整 */
@media (max-width: 992px) {
  .operation-section {
    flex-direction: column;
    align-items: flex-start;
  }

  .filter-group {
    width: 100%;
  }
}
</style>