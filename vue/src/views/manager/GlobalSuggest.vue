<template>
  <div class="xiaohongshu-style">
    <div class="card" style="margin-bottom: 5px">
      <el-input
          v-model="data.title"
          prefix-icon="Search"
          style="width: 240px; margin-right: 10px; height: 36px"
          placeholder="请输入饮食推荐标题查询"
      ></el-input>
      <el-button
          type="info"
          plain
          @click="load"
          style="height: 36px; padding: 0 16px; font-size: 14px"
      >查询</el-button>
      <el-button
          type="warning"
          plain
          style="height: 36px; margin: 0 10px; padding: 0 16px; font-size: 14px"
          @click="reset"
      >重置</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <div class="post-grid">
        <div
            class="post-card"
            v-for="item in data.tableData"
            :key="item.id"
            style="margin-bottom: 16px"
            @click="router.push('/manager/suggestDetail?id=' + item.id)"
        >
          <div class="post-image-container">
            <img
                :src="item.img"
                alt="饮食推荐图片"
                class="post-image"
                :style="{ 'border-radius': '6px' }"
            >
            <div class="meal-type-tag" v-if="item.mealType">
              {{ getMealTypeText(item.mealType) }}
            </div>
          </div>
          <div class="post-content">
            <div class="post-title" style="font-weight: 600; font-size: 14px; margin-bottom: 6px; line-height: 1.3">{{ item.title }}</div>
            <div class="post-desc" style="color: #666; font-size: 12px; margin-bottom: 8px; line-height: 1.4; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden">{{ item.description }}</div>
            <div class="post-meta">
              <div class="user-info">
                <img
                    :src="item.userAvatar || defaultUser.avatar"
                    alt="用户头像"
                    class="user-avatar"
                    :style="{ 'border-radius': '50%' }"
                >
                <span class="user-name" style="margin-left: 6px; font-size: 11px; color: #333">{{ item.userName || defaultUser.name }}</span>
              </div>
              <div class="post-stats">
                <div class="stat-item" style="display: flex; align-items: center; margin-left: 12px">
                  <el-icon style="color: #999; margin-right: 2px; font-size: 12px"><View /></el-icon>
                  <span style="font-size: 11px; color: #999">{{ item.readCount }}</span>
                </div>
                <div class="stat-item" style="display: flex; align-items: center; margin-left: 12px">
                  <el-icon style="color: #999; margin-right: 2px; font-size: 12px"><Clock /></el-icon>
                  <span style="font-size: 11px; color: #999">{{ item.time }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="card" v-if="data.total">
      <el-pagination
          @current-change="load"
          background
          layout="total, prev, pager, next"
          :page-size="data.pageSize"
          v-model:current-page="data.pageNum"
          :total="data.total"
          style="padding: 15px 0;"
      />
    </div>
  </div>
</template>

<script setup>
import { reactive, computed } from "vue";
import request from "@/utils/request.js";
import { ElMessage } from "element-plus";
import router from "@/router/index.js";

const data = reactive({
  title: null,
  tableData: [],
  pageNum: 1,
  pageSize: 6,
  total: 0,
  mealTypes: [
    { value: 1, label: '早餐' },
    { value: 2, label: '午餐' },
    { value: 3, label: '晚餐' },
    { value: 4, label: '加餐' }
  ]
})

// 默认用户信息
const defaultUser = {
  avatar: 'http://localhost:9090/files/download/1750849022541-本人.png',
  name: '张晓晨'
}

const getMealTypeText = (value) => {
  const item = data.mealTypes.find(item => item.value === value)
  return item ? item.label : value
}

const load = () => {
  request.get('/suggest/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      title: data.title,
    }
  }).then(res => {
    if (res.code === '200') {
      // 处理返回数据，确保每条记录都有默认头像和名称
      data.tableData = (res.data?.list || []).map(item => ({
        ...item,
        userAvatar: item.userAvatar || defaultUser.avatar,
        userName: item.userName || defaultUser.name
      }))
      data.total = res.data?.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}

load()

const reset = () => {
  data.title = null
  load()
}
</script>

<style scoped>
.xiaohongshu-style {
  padding: 16px;
  background-color: #f5f5f5;
}

.card {
  background: white;
  border-radius: 6px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.04);
  padding: 12px 16px;
  margin-bottom: 8px;
}

.post-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  grid-gap: 12px;
}

.post-card {
  background-color: white;
  border-radius: 6px;
  overflow: hidden;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.04);
  display: flex;
  flex-direction: column;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
  padding: 0;
}

.post-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.08);
}

.post-image-container {
  position: relative;
  width: 100%;
  padding-top: 100%;
  overflow: hidden;
}

.post-image {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.2s;
}

.post-card:hover .post-image {
  transform: scale(1.03);
}

.meal-type-tag {
  position: absolute;
  top: 8px;
  left: 8px;
  background-color: rgba(0, 0, 0, 0.6);
  color: white;
  padding: 2px 6px;
  border-radius: 3px;
  font-size: 10px;
  z-index: 1;
}

.post-content {
  padding: 8px 10px 10px;
}

.post-title {
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  line-height: 1.3;
}

.post-desc {
  overflow: hidden;
  text-overflow: ellipsis;
  line-height: 1.4;
}

.post-meta {
  display: flex;
  align-items: center;
  margin-top: 6px;
}

.user-info {
  display: flex;
  align-items: center;
}

.user-avatar {
  width: 18px;
  height: 18px;
  object-fit: cover;
}

.post-stats {
  display: flex;
  align-items: center;
  margin-left: auto;
  font-size: 10px;
}

.stat-item {
  display: flex;
  align-items: center;
  margin-left: 8px;
}
</style>