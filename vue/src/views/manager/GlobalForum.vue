<template>
  <div>
    <div class="card" style="margin-bottom: 10px">
      <el-input v-model="data.title" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入帖子标题查询"></el-input>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>

    <el-row :gutter="10">
      <!-- 遍历卡片，关键是给 el-col 内的卡片加固定高度样式 -->
      <el-col :span="12" v-for="item in data.tableData" :key="item.id">
        <!-- 外层卡片容器：固定高度 + 溢出隐藏，保证所有卡片高度一致 -->
        <div
            class="card forum-card"
            style="display: flex; grid-gap: 20px; margin-bottom: 10px; cursor: pointer; height:150px; overflow: hidden;"
            @click="router.push('/manager/forumDetail?id=' + item.id)"
        >
          <img
              style="width: 150px; height: 100px; border-radius: 5px"
              :src="item.img"
              @error="handleImageError($event, 'post')"
              :alt="item.title"
          >
          <!-- 内容区域：flex 占满剩余空间，标题/描述等按需限制高度 -->
          <div style="flex: 1; display: flex; flex-direction: column; justify-content: space-between;">
            <!-- 标题：固定行数或高度，避免差异 -->
            <div style="font-weight: bold; font-size: 16px; margin-bottom: 8px; height: 40px; line-height: 20px; overflow: hidden;" class="line2">
              {{ item.title }}
            </div>
            <!-- 描述：固定高度 + 多行溢出省略 -->
            <div style="color: #888; margin-bottom: 8px; height: 60px; line-height: 20px; font-size: 13px; overflow: hidden; text-overflow: ellipsis; display: -webkit-box; -webkit-line-clamp: 3; -webkit-box-orient: vertical;" class="line2">
              {{ item.description }}
            </div>
            <!-- 底部信息：居下对齐 -->
            <div style="display: flex; align-items: center; color: #666; font-size: 13px; margin-top: auto;">
              <img
                  style="width: 20px; height: 20px; border-radius: 50%"
                  :src="item.userAvatar || defaultAvatar"
                  @error="handleImageError($event, 'avatar')"
                  alt="用户头像"
              >
              <span style="margin-left: 5px; margin-right: 30px">{{ item.userName || defaultUserName }}</span>
              <el-icon style="position: relative; top: 2px"><View /></el-icon>
              <span style="margin-left: 5px; margin-right: 30px">{{ item.readCount }}</span>
              <el-icon style="position: relative; top: 2px"><Clock /></el-icon>
              <span style="margin-left: 5px;">{{ item.time }}</span>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

// 默认头像和默认用户名
const defaultAvatar = 'http://localhost:9090/files/download/1750666420015-本人.png';
const defaultPostImage = 'https://picsum.photos/300/200?random=post';
const defaultUserName = '张晓晨';

const data = reactive({
  title: null,
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
})

// 处理图片加载失败
const handleImageError = (event, type) => {
  if (type === 'avatar') {
    event.target.src = defaultAvatar;
  } else if (type === 'post') {
    event.target.src = defaultPostImage;
  }
}

const load = () => {
  request.get('/forum/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      title: data.title,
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
load()

const reset = () => {
  data.title = null;
  load();
};

</script>