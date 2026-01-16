<template>
  <div class="container">
    <!-- 欢迎语 -->
    <div class="card welcome-card" style="margin-bottom: 10px">
      尊敬的<b>{{ data.user?.name }}</b>，您好！欢迎使用本系统，祝您今天有个好心情！
    </div>

    <!-- 第一排：三个图表并排 -->
    <el-row :gutter="10" style="margin-bottom: 10px">
      <el-col :span="8">
        <div class="card chart-card">
          <div id="line1" style="height: 400px"></div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="card chart-card">
          <div id="line2" style="height: 400px"></div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="card chart-card">
          <div id="line3" style="height: 400px"></div>
        </div>
      </el-col>
    </el-row>

    <div>
      <el-row :gutter="10">
        <el-col :span="12">
          <div class="card" style="height: 400px">
            <div style="font-weight: bold; font-size: 18px; padding: 10px 0 30px 10px">系统公告</div>
            <el-timeline style="max-width: 600px">
              <el-timeline-item
                  color="orange"
                  v-for="(item, index) in data.noticeData"
                  :key="index"
                  :timestamp="item.time"
              >
                {{ item.content }}
              </el-timeline-item>
            </el-timeline>
          </div>
        </el-col>

        <el-col :span="12">
          <div class="card" style="height: 400px">
            <div style="font-weight: bold; font-size: 18px; padding: 10px 0 30px 10px">今日健康提醒</div>
            <div style="padding: 20px; font-size: 16px">
              <div style="margin-bottom: 10px">身体指标:
                <span style="margin-left: 20px; color:#15b315" v-if="data.record.body">已记录</span>
                <span style="margin-left: 20px; color: red" v-else>未记录</span>
              </div>
              <div style="margin-bottom: 10px">饮食情况:
                <span style="margin-left: 20px; color:#15b315" v-if="data.record.eating">已记录</span>
                <span style="margin-left: 20px; color: red" v-else>未记录</span>
              </div>
              <div style="margin-bottom: 10px">运动情况:
                <span style="margin-left: 20px; color:#15b315" v-if="data.record.sports">已记录</span>
                <span style="margin-left: 20px; color: red" v-else>未记录</span>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

  </div>
</template>

<script setup>
import { reactive, onMounted } from "vue";
import request from "@/utils/request.js";
import { ElMessage } from "element-plus";
import * as echarts from "echarts";

// 1. 体脂率图表配置
const lineOption1 = {
  title: { text: "近7天体脂率变化趋势", left: "center" },
  tooltip: { trigger: "axis" },
  legend: { left: "left" },
  xAxis: { name: "日期", type: "category", data: [] },
  yAxis: { name: "%", type: "value" },
  series: [
    {
      name: "体脂率",
      data: [],
      type: "line",
      smooth: true,
      areaStyle: { opacity: 0.8, color: "rgb(185,190,255)" },
      markPoint: { data: [{ type: "max", name: "Max" }, { type: "min", name: "Min" }] },
      markLine: { data: [{ type: "average", name: "Avg" }] },
    },
  ],
};

// 2. BMI 图表配置
const lineOption2 = {
  title: { text: "近7天BMI变化趋势", left: "center" },
  tooltip: { trigger: "axis" },
  legend: { left: "left" },
  xAxis: { name: "日期", type: "category", data: [] },
  yAxis: { name: "kg/m²", type: "value" },
  series: [
    {
      name: "BMI",
      data: [],
      type: "line",
      smooth: true,
      areaStyle: { opacity: 0.8, color: "rgb(185,190,255)" },
      markPoint: { data: [{ type: "max", name: "Max" }, { type: "min", name: "Min" }] },
      markLine: { data: [{ type: "average", name: "Avg" }] },
    },
  ],
};

// 3. 运动时长图表配置
const lineOption3 = {
  title: { text: "近7天运动时长趋势", left: "center" },
  tooltip: { trigger: "axis" },
  legend: { left: "left" },
  xAxis: { name: "日期", type: "category", data: [] },
  yAxis: { name: "分钟", type: "value" },
  series: [
    {
      name: "运动时长",
      data: [],
      type: "line",
      smooth: true,
      areaStyle: { opacity: 0.8, color: "rgb(185,190,255)" },
      markPoint: { data: [{ type: "max", name: "Max" }, { type: "min", name: "Min" }] },
      markLine: { data: [{ type: "average", name: "Avg" }] },
    },
  ],
};

// 响应式数据
const data = reactive({
  user: JSON.parse(localStorage.getItem("xm-user") || "{}"),
  noticeData: [],
  record: {},
});

// 图表渲染函数
function renderChart(domId, api, option) {
  const dom = document.getElementById(domId);
  if (!dom) return;

  const chartInstance = echarts.init(dom);
  request
      .get(api)
      .then((res) => {
        if (api.includes("selectLine1")) {
          option.xAxis.data = res.data.date || [];
          // 体脂率字段：后端返回的是 "Derived data"
          option.series[0].data = res.data["Derived data"] || [];
        } else if (api.includes("selectLine2")) {
          option.xAxis.data = res.data.date || [];
          option.series[0].data = res.data.BMI || [];
        } else if (api.includes("selectLine3")) {
          option.xAxis.data = res.data.date || [];
          option.series[0].data = res.data.during || [];
        }

        chartInstance.setOption(option);
      })
      .catch((error) => {
        console.error(`请求 ${api} 失败:`, error);
        ElMessage.error(`加载 ${option.title.text} 失败，请稍后重试`);
      });
}

// 页面挂载后执行
onMounted(() => {
  // 渲染三个图表
  renderChart("line1", "/selectLine1", lineOption1);
  renderChart("line2", "/selectLine2", lineOption2);
  renderChart("line3", "/selectLine3", lineOption3);

  // 加载系统公告
  loadNotice();

  //加载提示
  loadRecord();
});

// 加载系统公告
function loadNotice() {
  request.get("/notice/selectAll").then((res) => {
    if (res.code === "200") {
      data.noticeData = res.data;
    } else {
      ElMessage.error(res.msg || "加载公告失败");
    }
  });
}

function loadRecord() {
  request.get("/selectRecord").then((res) => {
    if (res.code === "200") {
      data.record = res.data;
    } else {
      ElMessage.error(res.msg || "加载健康记录失败");
    }
  });
}
</script>

<style scoped>
.container {
  width: 95%;
  margin: 0 auto;
}
.card {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}
.welcome-card {
  padding: 15px 20px;
  font-size: 16px;
}
.chart-card {
  padding: 20px;
  min-height: 400px;
}
.notice-card {
  padding: 15px;
  min-height: 200px;
}
.health-card {
  padding: 20px;
  min-height: 400px;
}
</style>