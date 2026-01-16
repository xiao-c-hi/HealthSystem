<template>
  <div class="manager-container">
    <div class="manager-header">
      <div class="manager-header-left">
        <img src="@/assets/imgs/logo.png" alt="">
        <div class="title">个人健康管理系统</div>
      </div>
      <div class="manager-header-center">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item :to="{ path: '/manager/home' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item>{{ router.currentRoute.value.meta.name }}</el-breadcrumb-item>
        </el-breadcrumb>
      </div>
      <div class="manager-header-right">
        <el-dropdown style="cursor: pointer">
          <div style="padding-right: 20px; display: flex; align-items: center">
            <img style="width: 40px; height: 40px; border-radius: 50%;" :src="data.user.avatar" alt="">
            <span style="margin-left: 5px; color: white">{{ data.user.name }}</span><el-icon color="#fff"><arrow-down /></el-icon>
          </div>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="router.push('/manager/person')">个人资料</el-dropdown-item>
              <el-dropdown-item @click="router.push('/manager/password')">修改密码</el-dropdown-item>
              <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>
    <!-- 下面部分开始 -->
    <div style="display: flex">
      <div class="manager-main-left">
        <el-menu :default-active="router.currentRoute.value.path"
                 :default-openeds="['1', '2','3','4','5','6']"
                 router
        >
          <el-menu-item index="/manager/home">
            <el-icon><HomeFilled /></el-icon>
            <span>系统首页</span>
          </el-menu-item>
          <el-menu-item index="/manager/GlobalForum">
            <el-icon><ChatDotRound /></el-icon>
            <span>健康论坛</span>
          </el-menu-item>
          <el-menu-item index="/manager/GlobalSuggest">
            <el-icon><Guide /></el-icon>
            <span>营养餐单</span>
          </el-menu-item>
          <el-sub-menu index="1">
            <template #title>
              <el-icon><Menu /></el-icon>
              <span>身体管理</span>
            </template>
            <el-menu-item index="/manager/bodyRecords">
              <el-icon><Collection /></el-icon>
              <span>身体指标记录</span>
            </el-menu-item>
            <el-menu-item index="/manager/bodyCompositionChart">
              <el-icon><Histogram /></el-icon>
              <span>身体指标分析</span>
            </el-menu-item>
            <el-menu-item index="/manager/medicalReports">
              <el-icon><Files /></el-icon>
              <span>体检报告记录</span>
            </el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="2">
            <template #title>
              <el-icon><Menu /></el-icon>
              <span>营养管理</span>
            </template>
            <el-menu-item index="/manager/dailyNutritionStandard">
              <el-icon><Memo /></el-icon>
              <span>每日营养标准记录</span>
            </el-menu-item>
            <el-menu-item index="/manager/eatingRecords">
              <el-icon><Memo /></el-icon>
              <span>饮食营养记录</span>
            </el-menu-item>
            <el-menu-item index="/manager/nutritionFunctions">
              <el-icon><Memo /></el-icon>
              <span>营养素作用记录</span>
            </el-menu-item>
            <el-menu-item index="/manager/nutritionRecords">
              <el-icon><Memo /></el-icon>
              <span>营养素功能记录</span>
            </el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="3">
            <template #title>
              <el-icon><Menu /></el-icon>
              <span>运动管理</span>
            </template>
            <el-menu-item index="/manager/sportsRecords">
              <el-icon><Basketball /></el-icon>
              <span>运动指标记录</span>
            </el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="4">
            <template #title>
              <el-icon><Menu /></el-icon>
              <span>饮食管理</span>
            </template>
            <el-menu-item index="/manager/foodRecords">
              <el-icon><Dish /></el-icon>
              <span>饮食记录</span>
            </el-menu-item>
            <el-menu-item index="/manager/nutritionCalculator" >
              <el-icon><Histogram /></el-icon>
              <span>饮食分析</span>
            </el-menu-item>
            <el-menu-item index="/manager/forum" >
              <el-icon><Reading /></el-icon>
              <span>饮食运动日记</span>
            </el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="5">
            <template #title>
              <el-icon><Menu /></el-icon>
              <span>信息管理</span>
            </template>
            <el-menu-item index="/manager/suggest"  >
              <el-icon><Document /></el-icon>
              <span>营养餐单推荐</span>
            </el-menu-item>
            <el-menu-item index="/manager/notice" v-if="data.user.role==='ADMIN'">
              <el-icon><Message /></el-icon>
              <span>系统公告</span>
            </el-menu-item>
            <el-menu-item index="/manager/comment" >
              <el-icon><Comment /></el-icon>
              <span>评论信息</span>
            </el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="6" v-if="data.user.role === 'ADMIN'">
            <template #title>
              <el-icon><Menu /></el-icon>
              <span>用户管理</span>
            </template>
            <el-menu-item index="/manager/admin">
              <el-icon><Avatar /></el-icon>
              <span>主账户信息</span>
            </el-menu-item>
            <el-menu-item index="/manager/user">
              <el-icon><UserFilled /></el-icon>
              <span>家庭成员信息</span>
            </el-menu-item>
          </el-sub-menu>
        </el-menu>
      </div>
      <div class="manager-main-right">
        <RouterView @updateUser="updateUser" />
      </div>
    </div>
    <!-- 下面部分结束 -->


  </div>
</template>

<script setup>
import { reactive } from "vue";
import router from "@/router/index.js";
import {ElMessage} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}')
})

const logout = () => {
  localStorage.removeItem('xm-user')
  router.push('/login')
}

const updateUser = () => {
  data.user =  JSON.parse(localStorage.getItem('xm-user') || '{}')
}

if (!data.user.id) {
  logout()
  ElMessage.error('请登录！')
}
</script>

<style scoped>
@import "@/assets/css/manager.css";
</style>