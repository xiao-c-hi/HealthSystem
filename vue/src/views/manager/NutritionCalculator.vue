<template>
  <div>
    <!-- 日期筛选区 -->
    <div class="card filter-bar" style="margin-bottom: 15px; display: flex; align-items: center; gap: 10px; flex-wrap: wrap;">
      <el-date-picker
          style="width: 240px;"
          v-model="data.date"
          type="date"
          placeholder="请选择日期查询"
          format="YYYY-MM-DD"
          value-format="YYYY-MM-DD"
      />
      <el-button
          type="primary"
          plain
          @click="getNutritionSummary"
      >
        <i class="el-icon-refresh-right" style="margin-right: 5px;"></i>获取营养汇总
      </el-button>
    </div>

    <!-- 营养汇总卡片 -->
    <div class="card nutrition-summary-card" style="margin-bottom: 15px; padding: 20px;">
      <div class="nutrition-header">
        <div class="nutrition-date">{{ nutritionData.date || '未选择日期' }}</div>
        <div class="nutrition-title">营养汇总</div>
      </div>
      <div class="nutrition-grid">
        <div v-for="(item, index) in nutritionItems" :key="index" class="nutrition-item">
          <div class="nutrition-label">{{ item.label }}</div>
          <div class="nutrition-value">
            {{ formatValue(nutritionData[item.key]) }}
            <span class="nutrition-unit">{{ item.unit }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 年龄+性别筛选区 -->
    <div class="card filter-bar" style="margin-bottom: 15px; display: flex; align-items: center; flex-wrap: wrap; gap: 10px;">
      <el-select
          style="width: 180px;"
          v-model="data.ageRange"
          placeholder="请选择年龄范围"
      >
        <el-option
            v-for="item in ageRangeOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
        />
      </el-select>
      <el-select
          style="width: 120px;"
          v-model="data.gender"
          placeholder="请选择性别"
      >
        <el-option label="男" :value="1" />
        <el-option label="女" :value="2" />
      </el-select>
      <el-button
          type="primary"
          plain
          @click="compareWithStandards"
          :disabled="!data.ageRange || !data.gender"
      >
        <i class="el-icon-s-data" style="margin-right: 5px;"></i>营养对比
      </el-button>
    </div>

    <!-- 营养标准对比卡片 -->
    <div class="card nutrition-standard-card" style="margin-bottom: 15px; padding: 20px;">
      <div class="nutrition-header">
        <div class="nutrition-date">
          营养标准对比 (年龄范围: {{ data.ageRange }}, 性别: {{ data.gender === 1 ? '男' : '女' }})
        </div>
        <div class="nutrition-title">摄入与标准对比</div>
      </div>
      <div class="nutrition-grid">
        <div v-for="(item, index) in nutritionCompareItems" :key="index" class="nutrition-item">
          <div class="nutrition-label">{{ item.label }}</div>
          <div class="compare-section">
            <span class="compare-value">{{ formatValue(nutritionData[item.key]) }}</span>
            <span class="compare-separator">/</span>
            <span class="standard-value">{{ formatValue(standardData?.[0]?.[item.standardKey] || 0) }}</span>
            <span class="nutrition-unit">{{ item.unit }}</span>
          </div>
          <div class="status-advice">
            <div class="compare-status" :class="getStatusClass(item.key)">
              {{ getStatusText(item.key) }}
            </div>
            <div class="compare-advice">
              {{ getAdvice(item.key) }}
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 新增：营养餐单推荐卡片 -->
    <div class="card meal-recommendation-card" style="margin-bottom: 15px; padding: 20px;">
      <div class="nutrition-header">
        <div class="nutrition-title">营养餐单推荐</div>
        <div class="nutrition-date">
          {{ nutritionData.date || '今日' }} 营养补充计划
        </div>
      </div>

      <div v-if="hasCompared && mealRecommendation" class="meal-recommendation">
        <div class="meal-section">
          <div class="meal-title">早餐</div>
          <div class="meal-content">
            <div v-for="(item, index) in mealRecommendation.breakfast" :key="index" class="meal-item">
              {{ item }}
            </div>
          </div>
        </div>
        <div class="meal-section">
          <div class="meal-title">午餐</div>
          <div class="meal-content">
            <div v-for="(item, index) in mealRecommendation.lunch" :key="index" class="meal-item">
              {{ item }}
            </div>
          </div>
        </div>
        <div class="meal-section">
          <div class="meal-title">晚餐</div>
          <div class="meal-content">
            <div v-for="(item, index) in mealRecommendation.dinner" :key="index" class="meal-item">
              {{ item }}
            </div>
          </div>
        </div>
      </div>

      <div v-else class="meal-prompt">
        <div style="text-align: center; padding: 20px; color: #909399;">
          <i class="el-icon-info" style="margin-right: 8px;"></i>
          请先进行营养对比，以生成个性化餐单推荐
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref, onMounted } from "vue";
import request from "@/utils/request.js";
import { ElMessage } from "element-plus";

const baseUrl = import.meta.env.VITE_BASE_URL;

// 年龄范围选项
const ageRangeOptions = [
  { label: "0.0~0.5", value: "0.0~0.5" },
  { label: "0.5~1", value: "0.5~1" },
  { label: "1~3", value: "1~3" },
  { label: "4~6", value: "4~6" },
  { label: "7~10", value: "7~10" },
  { label: "11~14", value: "11~14" },
  { label: "15~18", value: "15~18" },
  { label: "19~22", value: "19~22" },
  { label: "23~50", value: "23~50" },
  { label: "51+", value: "51+" },
];

// 核心数据
const data = reactive({
  user: JSON.parse(localStorage.getItem("xm-user") || "{}"),
  date: null,
  ageRange: null,
  gender: null,
});

const nutritionData = reactive({
  date: null,
  totalCalorie: 0,
  totalProtein: 0,
  totalFat: 0,
  totalCarbohydrate: 0,
  totalVitaminA: 0,
  totalVitaminC: 0,
  totalCalcium: 0,
  totalIron: 0,
});

// 营养标准数据
const standardData = ref([{
  energy: 0,
  protein: 0,
  vitaminA: 0,
  vitaminC: 0,
  calcium: 0,
  iron: 0
}]);

// 新增：餐单推荐数据
const hasCompared = ref(false);
const mealRecommendation = ref(null);

// 营养项配置
const nutritionItems = [
  { key: "totalCalorie", label: "总热量", unit: "千卡" },
  { key: "totalProtein", label: "蛋白质", unit: "克" },
  { key: "totalFat", label: "脂肪", unit: "克" },
  { key: "totalCarbohydrate", label: "碳水化合物", unit: "克" },
  { key: "totalVitaminA", label: "维生素A", unit: "IU" },
  { key: "totalVitaminC", label: "维生素C", unit: "毫克" },
  { key: "totalCalcium", label: "钙", unit: "毫克" },
  { key: "totalIron", label: "铁", unit: "毫克" },
];

const nutritionCompareItems = [
  { key: "totalCalorie", label: "总热量", unit: "千卡", standardKey: "energy" },
  { key: "totalProtein", label: "蛋白质", unit: "克", standardKey: "protein" },
  { key: "totalVitaminA", label: "维生素A", unit: "IU", standardKey: "vitaminA" },
  { key: "totalVitaminC", label: "维生素C", unit: "毫克", standardKey: "vitaminC" },
  { key: "totalCalcium", label: "钙", unit: "毫克", standardKey: "calcium" },
  { key: "totalIron", label: "铁", unit: "毫克", standardKey: "iron" },
];

// 营养建议映射
const adviceMap = {
  totalCalorie: {
    deficient: "热量不足，建议增加主食（米饭/面条）、瘦肉/鱼类等优质蛋白。",
    excess: "热量过量，减少油炸/甜食，增加运动消耗。",
    adequate: "热量充足，保持均衡饮食。",
  },
  totalProtein: {
    deficient: "蛋白不足，多吃鸡蛋/牛奶/豆类/瘦肉，满足修复需求。",
    excess: "蛋白过量，减少肉类，搭配蔬菜代谢。",
    adequate: "蛋白充足，保持多样来源。",
  },
  totalVitaminA: {
    deficient: "维A不足，多吃胡萝卜/南瓜/动物肝脏，保护视力皮肤。",
    excess: "维A过量（脂溶性），减少动物肝脏摄入。",
    adequate: "维A充足，继续通过深色蔬菜补充。",
  },
  totalVitaminC: {
    deficient: "维C不足，多吃橙子/柠檬/西兰花，增强免疫力。",
    excess: "维C过量（水溶性），优先天然食物补充。",
    adequate: "维C充足，保持吃新鲜蔬果。",
  },
  totalCalcium: {
    deficient: "钙不足，多喝牛奶/豆制品/深绿蔬菜，必要时补钙。",
    excess: "钙过量，避免多钙剂，多晒太阳促进吸收。",
    adequate: "钙充足，继续通过奶制品补充。",
  },
  totalIron: {
    deficient: "铁不足，多吃红肉/动物血/菠菜，搭配维C（如橙子）促进吸收。",
    excess: "铁过量（血红素铁），避免过量红肉，定期检查。",
    adequate: "铁充足，保持均衡饮食防贫血。",
  },
};

// 方法定义
const formatValue = (value) => {
  if (value === null || value === undefined) return "0";
  return Number(value).toFixed(1);
};

const getNutritionSummary = () => {
  if (!data.date) {
    ElMessage.warning("请选择日期");
    return;
  }
  request.get("/foodRecords/daily-nutrition", {
    params: { userId: data.user.id, date: data.date },
  })
      .then((res) => {
        if (res.code === "200" && res.data) {
          Object.assign(nutritionData, res.data);
          nutritionData.date = data.date;
        } else {
          resetNutritionData();
          nutritionData.date = data.date;
          ElMessage.info("该日期无营养数据");
        }
      })
      .catch(() => {
        resetNutritionData();
        nutritionData.date = data.date;
        ElMessage.error("获取营养数据失败");
      });
};

const resetNutritionData = () => {
  nutritionData.totalCalorie = 0;
  nutritionData.totalProtein = 0;
  nutritionData.totalFat = 0;
  nutritionData.totalCarbohydrate = 0;
  nutritionData.totalVitaminA = 0;
  nutritionData.totalVitaminC = 0;
  nutritionData.totalCalcium = 0;
  nutritionData.totalIron = 0;
};

const compareWithStandards = () => {
  if (!data.ageRange || !data.gender) {
    ElMessage.warning("请选择年龄范围和性别");
    return;
  }
  hasCompared.value = false;

  request.get("/dailyNutrientStandards/queryByCondition2", {
    params: { ageRange: data.ageRange, gender: data.gender },
  })
      .then((res) => {
        console.log('查询结果:', res);
        if (res.code === "200" && res.data?.length > 0) {
          standardData.value = res.data;
          hasCompared.value = true;
          generateMealRecommendation();
        } else {
          standardData.value = [{
            energy: 0,
            protein: 0,
            vitaminA: 0,
            vitaminC: 0,
            calcium: 0,
            iron: 0
          }];
          ElMessage.info("未找到对应营养标准，显示默认值0");
          hasCompared.value = true;
          generateMealRecommendation();
        }
      })
      .catch(() => {
        standardData.value = [{
          energy: 0,
          protein: 0,
          vitaminA: 0,
          vitaminC: 0,
          calcium: 0,
          iron: 0
        }];
        ElMessage.error("获取标准数据失败，显示默认值0");
        hasCompared.value = true;
        generateMealRecommendation();
      });
};

// 新增：生成营养餐单推荐
const generateMealRecommendation = () => {
  mealRecommendation.value = {
    breakfast: [],
    lunch: [],
    dinner: []
  };

  // 基础餐单（均衡饮食）
  const baseRecommendation = {
    breakfast: [
      "全麦面包2片 + 鸡蛋1个",
      "牛奶200ml",
      "苹果1个"
    ],
    lunch: [
      "米饭150g",
      "清蒸鱼150g",
      "西兰花200g"
    ],
    dinner: [
      "杂粮饭100g",
      "豆腐汤1碗",
      "青菜200g"
    ]
  };

  // 根据营养状况调整餐单
  const deficiencies = [];

  // 检查每种营养的不足情况
  nutritionCompareItems.forEach(item => {
    const intake = nutritionData[item.key];
    const standard = standardData.value[0][item.standardKey] || 0;

    if (standard > 0 && intake < standard * 0.8) {
      deficiencies.push(item.key);
    }
  });

  // 没有不足时使用基础餐单
  if (deficiencies.length === 0) {
    mealRecommendation.value = baseRecommendation;
    return;
  }

  // 根据主要不足项定制餐单
  if (deficiencies.includes("totalCalorie")) {
    mealRecommendation.value.breakfast = [
      "燕麦粥1碗（燕麦50g + 牛奶200ml）",
      "香蕉1根",
      "水煮蛋2个"
    ];
    mealRecommendation.value.lunch = [
      "米饭200g",
      "红烧鸡腿1个（约150g）",
      "土豆炖牛肉（牛肉100g + 土豆150g）",
      "蔬菜沙拉200g"
    ];
    mealRecommendation.value.dinner = [
      "意大利面150g（配番茄肉酱）",
      "烤三文鱼150g",
      "蒸南瓜200g"
    ];
  }
  else if (deficiencies.includes("totalProtein")) {
    mealRecommendation.value.breakfast = [
      "希腊酸奶150g + 坚果20g",
      "蛋白煎饼（蛋白3个 + 全麦粉50g）",
      "橙子1个"
    ];
    mealRecommendation.value.lunch = [
      "糙米饭150g",
      "香煎鸡胸肉200g",
      "豆腐炒蔬菜（豆腐150g + 蔬菜200g）"
    ];
    mealRecommendation.value.dinner = [
      "藜麦饭100g",
      "清蒸虾200g",
      "凉拌黑木耳100g"
    ];
  }
  else if (deficiencies.includes("totalVitaminA")) {
    mealRecommendation.value.breakfast = [
      "胡萝卜汁200ml",
      "菠菜鸡蛋饼（菠菜100g + 鸡蛋2个）",
      "芒果1个"
    ];
    mealRecommendation.value.lunch = [
      "南瓜饭150g",
      "番茄炒蛋（番茄200g + 鸡蛋2个）",
      "清炒红薯叶200g"
    ];
    mealRecommendation.value.dinner = [
      "紫薯粥1碗",
      "胡萝卜炒牛肉（胡萝卜150g + 牛肉100g）",
      "凉拌菠菜100g"
    ];
  }
  else if (deficiencies.includes("totalVitaminC")) {
    mealRecommendation.value.breakfast = [
      "鲜榨橙汁200ml",
      "草莓蓝莓酸奶杯",
      "全麦吐司2片"
    ];
    mealRecommendation.value.lunch = [
      "番茄鸡蛋面（番茄200g + 鸡蛋2个）",
      "清炒青椒200g",
      "猕猴桃1个"
    ];
    mealRecommendation.value.dinner = [
      "彩椒炒鸡胸肉（彩椒150g + 鸡胸肉150g）",
      "西兰花200g",
      "奇异果1个"
    ];
  }
  else if (deficiencies.includes("totalCalcium")) {
    mealRecommendation.value.breakfast = [
      "牛奶250ml + 麦片50g",
      "奶酪三明治",
      "无花果2个"
    ];
    mealRecommendation.value.lunch = [
      "豆腐汤（豆腐200g + 海带50g）",
      "芝麻酱拌菠菜200g",
      "酸奶150g"
    ];
    mealRecommendation.value.dinner = [
      "芝士焗红薯",
      "小炒虾皮150g",
      "小白菜豆腐汤"
    ];
  }
  else if (deficiencies.includes("totalIron")) {
    mealRecommendation.value.breakfast = [
      "红枣小米粥1碗",
      "水煮蛋2个",
      "葡萄干20g"
    ];
    mealRecommendation.value.lunch = [
      "牛肉炒菠菜（牛肉150g + 菠菜200g）",
      "猪肝汤1碗",
      "橙子1个（促进铁吸收）"
    ];
    mealRecommendation.value.dinner = [
      "黑木耳炒肉片（黑木耳100g + 瘦肉150g）",
      "紫菜蛋花汤",
      "樱桃番茄100g"
    ];
  }
  else {
    // 多个不足项时使用综合餐单
    mealRecommendation.value.breakfast = [
      "全麦面包2片 + 鸡蛋1个 + 奶酪1片",
      "混合坚果奶昔（牛奶200ml + 香蕉1根 + 坚果20g）"
    ];
    mealRecommendation.value.lunch = [
      "藜麦饭150g",
      "三文鱼150g",
      "混合蔬菜沙拉（菠菜+胡萝卜+番茄）200g"
    ];
    mealRecommendation.value.dinner = [
      "牛肉蔬菜粥（牛肉100g + 糙米50g + 菠菜100g）",
      "凉拌海带丝100g",
      "猕猴桃1个"
    ];
  }
};

const getStatusClass = (key) => {
  const intake = nutritionData[key];
  const standard = standardData.value?.[0]?.[getStandardKey(key)] || 0;
  if (standard === 0) return "";
  if (!intake || !standard) return "";
  if (intake >= standard * 1.2) return "status-excess";
  if (intake < standard * 0.8) return "status-deficient";
  return "status-adequate";
};

const getStandardKey = (key) => {
  const keyMap = {
    totalCalorie: "energy",
    totalProtein: "protein",
    totalVitaminA: "vitaminA",
    totalVitaminC: "vitaminC",
    totalCalcium: "calcium",
    totalIron: "iron",
  };
  return keyMap[key] || key;
};

const getStatusText = (key) => {
  const intake = nutritionData[key];
  const standard = standardData.value?.[0]?.[getStandardKey(key)] || 0;
  if (standard === 0) return "无标准";
  if (!intake || !standard) return "";
  const percent = ((intake / standard) * 100).toFixed(1);
  if (intake >= standard * 1.2) return `过量${percent}%`;
  if (intake < standard * 0.8) return `缺口${percent}%`;
  return "充足";
};

const getAdvice = (key) => {
  const status = getStatusText(key);
  if (status === "无标准") return "暂无标准数据，无法提供建议。";
  const statusKey = status.includes('过量') ? 'excess'
      : status.includes('缺口') ? 'deficient'
          : 'adequate';
  return adviceMap[key]?.[statusKey] || '暂无建议';
};

// 生命周期：初始化默认数据
onMounted(() => {
  const today = new Date();
  data.date = `${today.getFullYear()}-${String(today.getMonth() + 1).padStart(2, "0")}-${String(today.getDate()).padStart(2, "0")}`;
  nutritionData.date = data.date;
  standardData.value = [{
    energy: 0,
    protein: 0,
    vitaminA: 0,
    vitaminC: 0,
    calcium: 0,
    iron: 0
  }];
});
</script>

<style scoped>
.card {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  padding: 15px;
  margin-bottom: 15px;
}

.filter-bar {
  align-items: center;
  flex-wrap: wrap;
}

.nutrition-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #f0f0f0;
}
.nutrition-date {
  font-size: 16px;
  font-weight: bold;
  color: #606266;
}
.nutrition-title {
  font-size: 18px;
  font-weight: bold;
  color: #409eff;
}

/* 营养汇总：4列布局 */
.nutrition-summary-card .nutrition-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
}

/* 对比卡片：两两一排（强制3列） */
.nutrition-standard-card .nutrition-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.nutrition-item {
  text-align: center;
  padding: 20px;
  border-radius: 12px;
  background: #f8fafc;
  border: 1px solid #ebeef5;
  box-shadow: 0 4px 12px rgba(0,0,0,0.08);
  transition: all 0.3s;
}
.nutrition-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  border-color: #409eff;
}

.nutrition-label {
  font-size: 16px;
  color: #606266;
  margin-bottom: 12px;
  font-weight: 500;
}
.compare-section {
  display: flex;
  align-items: baseline;
  justify-content: center;
  margin-bottom: 8px;
}
.compare-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-right: 8px;
}
.compare-separator {
  color: #909399;
}
.standard-value {
  font-size: 16px;
  color: #606266;
  margin-right: 4px;
}
.nutrition-unit {
  font-size: 14px;
  color: #909399;
}

.status-advice {
  margin-top: 10px;
}
.compare-status {
  font-size: 12px;
  padding: 4px 8px;
  border-radius: 4px;
  margin-bottom: 6px;
}
.compare-advice {
  font-size: 12px;
  color: #666;
  line-height: 1.4;
}
.status-adequate {
  background: var(--el-color-success-light-9);
  color: var(--el-color-success);
}
.status-deficient {
  background: var(--el-color-danger-light-9);
  color: var(--el-color-danger);
}
.status-excess {
  background: var(--el-color-warning-light-9);
  color: var(--el-color-warning);
}

/* 新增：营养餐单推荐样式 */
.meal-recommendation-card .nutrition-header {
  margin-bottom: 15px;
}

.meal-recommendation {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.meal-section {
  background: #f9fbfd;
  border-radius: 12px;
  padding: 15px;
  border: 1px solid #ebeef5;
}

.meal-title {
  font-size: 16px;
  font-weight: bold;
  color: #409eff;
  text-align: center;
  padding-bottom: 10px;
  margin-bottom: 10px;
  border-bottom: 1px dashed #dcdfe6;
}

.meal-content {
  min-height: 120px;
}

.meal-item {
  font-size: 14px;
  color: #606266;
  padding: 8px 0;
  border-bottom: 1px solid #f0f0f0;
}

.meal-item:last-child {
  border-bottom: none;
}

.meal-prompt {
  text-align: center;
  padding: 30px 0;
  color: #909399;
  font-size: 14px;
}

/* 响应式：小屏幕单列 */
@media (max-width: 768px) {
  .nutrition-summary-card .nutrition-grid,
  .nutrition-standard-card .nutrition-grid {
    grid-template-columns: 1fr;
  }

  .meal-recommendation {
    grid-template-columns: 1fr;
  }
}
</style>