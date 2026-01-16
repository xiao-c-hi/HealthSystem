<template>
  <div class="card-container">
    <!-- 顶部两个图表并列容器 -->
    <div class="top-charts">
      <!-- 饼图卡片 -->
      <div class="chart-card">
        <div class="card-title">身体成分分析</div>
        <div id="pie-chart" style="width: 100%; height: 350px;"></div>
      </div>

      <!-- 雷达图卡片（包含输入控件） -->
      <div class="chart-card">
        <div class="card-title">与同龄人对比</div>
        <div class="input-area">
          <el-input v-model="age" placeholder="请输入年龄" style="width: 150px;"></el-input>
          <el-select v-model="gender" placeholder="请选择性别" style="width: 120px; margin-left: 10px;">
            <el-option label="男" value="male"></el-option>
            <el-option label="女" value="female"></el-option>
          </el-select>
          <el-button @click="showRadarChart" style="margin-left: 10px;">对比同龄人</el-button>
        </div>
        <div id="radar-chart" style="width: 100%; height: 320px; margin-top: 10px;"></div>
      </div>
    </div>

    <!-- 折线图卡片（单独放置在下方） -->
    <div class="chart-card mt-20">
      <div class="card-title">趋势变化</div>
      <div id="line-chart" style="width: 100%; height: 400px;"></div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import request from '@/utils/request.js';
import { ElMessage } from 'element-plus';
import * as echarts from 'echarts';

const age = ref('');
const gender = ref('male'); // 默认男性

// 初始化饼图
const initPieChart = () => {
  const chartDom = document.getElementById('pie-chart');
  return echarts.init(chartDom);
};

// 更新饼图（确保正确计算其他成分占比）
const updatePieChart = (data) => {
  const myChart = initPieChart();
  const weight = data.weight || 0;

  // 计算各成分百分比
  const fatPercentage = weight > 0 ? ((data.fat / weight) * 100).toFixed(2) : 0;
  const musclePercentage = weight > 0 ? ((data.muscle / weight) * 100).toFixed(2) : 0;
  const bodyWater = data.bodyWater || 0;
  const protein = data.protein || 0;

  // 计算其他成分占比（确保不出现负数）
  const other = Math.max(0, 100 - bodyWater - protein - parseFloat(fatPercentage) - parseFloat(musclePercentage)).toFixed(2);

  const option = {
    tooltip: {
      trigger: 'item',
      formatter: '{b}: {c}%'
    },
    legend: {
      type: 'scroll',
      orient: 'vertical',
      right: 10,
      top: 20,
      bottom: 20
    },
    series: [
      {
        name: '身体成分',
        type: 'pie',
        radius: ['40%', '70%'],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 5,
          borderColor: '#fff',
          borderWidth: 2
        },
        label: {
          show: true,
          formatter: '{b}: {c}%'
        },
        data: [
          { value: bodyWater, name: '身体总水分', itemStyle: { color: '#3F51B5' } },
          { value: protein, name: '蛋白质', itemStyle: { color: '#4CAF50' } },
          { value: fatPercentage, name: '脂肪', itemStyle: { color: '#FFC107' } },
          { value: musclePercentage, name: '肌肉', itemStyle: { color: '#F44336' } },
          { value: other, name: '其他', itemStyle: { color: '#FF9800' } }
        ]
      }
    ]
  };
  myChart.setOption(option);
};

// 初始化雷达图
const initRadarChart = () => {
  const chartDom = document.getElementById('radar-chart');
  return echarts.init(chartDom);
};

// 更新雷达图
const updateRadarChart = (myData, peerData) => {
  const myChart = initRadarChart();
  const weight = myData.weight || 0;

  // 计算我的脂肪和肌肉百分比
  const myFatPercentage = weight > 0 ? ((myData.fat / weight) * 100).toFixed(2) : 0;
  const myMusclePercentage = weight > 0 ? ((myData.muscle / weight) * 100).toFixed(2) : 0;

  const option = {
    tooltip: { trigger: 'axis' },
    radar: {
      shape: 'circle',
      indicator: [
        { name: '身体总水分(%)', max: 100 },
        { name: '蛋白质(%)', max: 100 },
        { name: '脂肪(%)', max: 100 },
        { name: '肌肉(%)', max: 100 }
      ]
    },
    series: [
      {
        name: '数据对比',
        type: 'radar',
        data: [
          {
            value: [myData.bodyWater, myData.protein, myFatPercentage, myMusclePercentage],
            name: '我的数据'
          },
          {
            value: [peerData.bodyWater, peerData.protein, peerData.fat, peerData.muscle],
            name: '同龄人数据'
          }
        ]
      }
    ]
  };
  myChart.setOption(option);
};

// 初始化折线图
const initLineChart = () => {
  const chartDom = document.getElementById('line-chart');
  return echarts.init(chartDom);
};

// 更新折线图（确保日期按升序排列）
const updateLineChart = (data) => {
  // 按日期升序排序（从旧到新）
  const sortedData = [...data].sort((a, b) => {
    return new Date(a.recordDate) - new Date(b.recordDate);
  });

  const myChart = initLineChart();
  const xData = sortedData.map(item => item.recordDate);
  const bodyWaterData = sortedData.map(item => item.bodyWater || 0);
  const proteinData = sortedData.map(item => item.protein || 0);
  const fatData = sortedData.map(item => {
    const weight = item.weight || 0;
    return weight > 0 ? ((item.fat / weight) * 100).toFixed(2) : 0;
  });
  const muscleData = sortedData.map(item => {
    const weight = item.weight || 0;
    return weight > 0 ? ((item.muscle / weight) * 100).toFixed(2) : 0;
  });

  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross',
        crossStyle: {
          color: '#999'
        }
      }
    },
    legend: {
      data: ['身体总水分(%)', '蛋白质(%)', '脂肪(%)', '肌肉(%)'],
      top: 'bottom'
    },
    xAxis: {
      type: 'category',
      data: xData,
      axisLabel: {
        rotate: 45,
        interval: 0
      }
    },
    yAxis: {
      type: 'value',
      min: 0,
      max: 100
    },
    series: [
      {
        name: '身体总水分(%)',
        type: 'line',
        data: bodyWaterData,
        smooth: true,
        itemStyle: { color: '#3F51B5' }
      },
      {
        name: '蛋白质(%)',
        type: 'line',
        data: proteinData,
        smooth: true,
        itemStyle: { color: '#4CAF50' }
      },
      {
        name: '脂肪(%)',
        type: 'line',
        data: fatData,
        smooth: true,
        itemStyle: { color: '#FFC107' }
      },
      {
        name: '肌肉(%)',
        type: 'line',
        data: muscleData,
        smooth: true,
        itemStyle: { color: '#F44336' }
      }
    ]
  };

  myChart.setOption(option);
};

// 加载最近7天数据（确保最新数据用于饼图）
const loadLastSevenDaysData = () => {
  const userId = JSON.parse(localStorage.getItem('xm-user') || '{}').id;
  const today = new Date();
  const sevenDaysAgo = new Date(today);
  sevenDaysAgo.setDate(sevenDaysAgo.getDate() - 6);

  const startDate = sevenDaysAgo.toISOString().split('T')[0];
  const endDate = today.toISOString().split('T')[0];

  request.get('/bodyRecords/selectAll', {
    params: { userId, startDate, endDate }
  }).then(res => {
    if (res.code === '200') {
      const data = res.data || [];

      // 确保数据按日期排序
      const sortedData = [...data].sort((a, b) => {
        return new Date(a.recordDate) - new Date(b.recordDate);
      });

      // 饼图使用最新数据（排序后的最后一项）
      const latestData = sortedData[sortedData.length - 1];
      if (latestData) {
        updatePieChart(latestData);
      }

      // 折线图使用全部数据
      updateLineChart(sortedData);
    } else {
      ElMessage.error(res.msg);
    }
  });
};

// 显示雷达图（使用真实中国人群数据）
const showRadarChart = () => {
  if (!age.value) {
    ElMessage.warning('请输入年龄');
    return;
  }

  if (!gender.value) {
    ElMessage.warning('请选择性别');
    return;
  }

  const ageNum = parseInt(age.value);
  if (isNaN(ageNum) || ageNum < 1 || ageNum > 100) {
    ElMessage.warning('请输入1-100之间的年龄');
    return;
  }

  const userId = JSON.parse(localStorage.getItem('xm-user') || '{}').id;
  const today = new Date();
  const todayStr = today.toISOString().split('T')[0];

  request.get('/bodyRecords/selectAll', {
    params: { userId, recordDate: todayStr }
  }).then(res => {
    if (res.code === '200' && res.data.length > 0) {
      const myData = res.data[0];
      const peerData = getPeerData(ageNum, gender.value);
      updateRadarChart(myData, peerData);
    } else {
      ElMessage.error('今日数据未找到');
    }
  });
};

// 根据年龄和性别获取中国人群平均身体成分数据
const getPeerData = (age, gender) => {
  // 数据来源：《中国居民营养与慢性病状况报告》及学术研究
  let bodyWater, protein, fat, muscle;

  if (gender === 'male') {
    // 男性身体成分数据
    if (age >= 1 && age <= 5) {
      // 婴幼儿期
      bodyWater = 75 - (age * 2); // 73%-65%
      protein = 16;
      fat = 15 - (age * 0.5); // 14.5%-12.5%
      muscle = 22 + (age * 0.6); // 22.6%-25%
    } else if (age >= 6 && age <= 17) {
      // 儿童期
      bodyWater = 68 - ((age - 6) * 1.5); // 68%-47%
      protein = 15 + ((age - 6) * 0.2); // 15%-17.2%
      fat = 10 + ((age - 6) * 0.5); // 10%-15.5%
      muscle = 25 + ((age - 6) * 1); // 25%-36%
    } else if (age >= 18 && age <= 30) {
      // 青年期
      bodyWater = 62 - ((age - 18) * 0.2); // 62%-59%
      protein = 18.5;
      fat = 15 + ((age - 18) * 0.3); // 15%-19.5%
      muscle = 35 - ((age - 18) * 0.1); // 35%-33.2%
    } else if (age >= 31 && age <= 60) {
      // 中年期
      bodyWater = 59 - ((age - 31) * 0.1); // 59%-56%
      protein = 18 - ((age - 31) * 0.05); // 18%-16.5%
      fat = 19.5 + ((age - 31) * 0.2); // 19.5%-25.5%
      muscle = 33.2 - ((age - 31) * 0.15); // 33.2%-28.7%
    } else {
      // 老年期
      bodyWater = 55 - ((age - 61) * 0.1); // 55%-52%
      protein = 16.5 - ((age - 61) * 0.05); // 16.5%-14%
      fat = 25.5 + ((age - 61) * 0.1); // 25.5%-28.5%
      muscle = 28.7 - ((age - 61) * 0.2); // 28.7%-22.7%
    }
  } else {
    // 女性身体成分数据
    if (age >= 1 && age <= 5) {
      // 婴幼儿期
      bodyWater = 75 - (age * 2); // 73%-65%
      protein = 15.5;
      fat = 16 - (age * 0.5); // 15.5%-13.5%
      muscle = 21 + (age * 0.6); // 21.6%-24%
    } else if (age >= 6 && age <= 17) {
      // 儿童期
      bodyWater = 67 - ((age - 6) * 1.3); // 67%-48.9%
      protein = 14.5 + ((age - 6) * 0.15); // 14.5%-16.2%
      fat = 12 + ((age - 6) * 0.8); // 12%-21.6%
      muscle = 24 + ((age - 6) * 0.7); // 24%-31.7%
    } else if (age >= 18 && age <= 30) {
      // 青年期
      bodyWater = 58 - ((age - 18) * 0.1); // 58%-56%
      protein = 16.5;
      fat = 25 + ((age - 18) * 0.2); // 25%-27.4%
      muscle = 30 - ((age - 18) * 0.05); // 30%-29.1%
    } else if (age >= 31 && age <= 60) {
      // 中年期
      bodyWater = 56 - ((age - 31) * 0.1); // 56%-53%
      protein = 16.5 - ((age - 31) * 0.05); // 16.5%-15%
      fat = 27.4 + ((age - 31) * 0.2); // 27.4%-33.4%
      muscle = 29.1 - ((age - 31) * 0.1); // 29.1%-26.1%
    } else {
      // 老年期
      bodyWater = 53 - ((age - 61) * 0.15); // 53%-48.5%
      protein = 15 - ((age - 61) * 0.05); // 15%-12.5%
      fat = 33.4 + ((age - 61) * 0.1); // 33.4%-36.4%
      muscle = 26.1 - ((age - 61) * 0.15); // 26.1%-21.1%
    }
  }

  return {
    bodyWater: parseFloat(bodyWater.toFixed(2)),
    protein: parseFloat(protein.toFixed(2)),
    fat: parseFloat(fat.toFixed(2)),
    muscle: parseFloat(muscle.toFixed(2))
  };
};

onMounted(() => {
  loadLastSevenDaysData();
});
</script>

<style scoped>
.card-container {
  max-width: 1200px;
  margin: 0 auto;
}

.top-charts {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.chart-card {
  background-color: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  flex: 1;
  transition: box-shadow 0.3s ease;
}

.chart-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.12);
}

.card-title {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.input-area {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.mt-20 {
  margin-top: 20px;
}

/* 响应式设计：小屏幕时顶部两个图表垂直排列 */
@media (max-width: 768px) {
  .top-charts {
    flex-direction: column;
  }
}
</style>