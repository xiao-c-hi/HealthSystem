<template>
  <div style="width: 60%; margin: 10px auto">
    <div class="card" style="padding: 20px; margin-bottom: 20px">
      <div style="text-align: center; font-size: 25px; font-weight: bold; margin-bottom: 20px">{{ data.suggest.title }}</div>
      <div style="display: flex; align-items: center; justify-content: center; color: #666; font-size: 13px; margin-bottom: 20px">
        <el-icon style="position: relative; top: 2px"><User /></el-icon>
        <span style="margin-left: 5px; margin-right: 20px">{{ data.suggest.userName }}</span>
        <el-icon style="position: relative; top: 2px"><View /></el-icon>
        <span style="margin-left: 5px; margin-right: 20px">{{ data.suggest.readCount }}</span>
        <el-icon style="position: relative; top: 2px"><Clock /></el-icon>
        <span style="margin-left: 5px;">{{ data.suggest.time }}</span>
      </div>

      <div style="padding: 20px; font-size: 16px; color: #444; line-height: 24px" v-html="data.suggest.content"></div>
    </div>

  </div>
</template>

<script setup>
import { reactive } from "vue";
import router from "@/router/index.js";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  id: router.currentRoute.value.query.id,
  suggest: {},
  form: {},
  total: 0,
  pageNum: 1,
  pageSize: 5,
  commentList: [],
  commentCount: 0
})

request.get('/suggest/selectById/' + data.id).then(res => {
  data.suggest = res.data
})

const deleteComment = (id) => {
  ElMessageBox.confirm('删除后无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/comment/deepDelete/' + id).then(res => {
      if (res.code === '200') {
        ElMessage.success("删除成功")
        loadComment()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}

const handleReply = (comment) => {
  comment.showReply = !comment.showReply
  comment.replyContent = null
}

const add = (comment) => {
  if (comment) {   // 回复
    if (!comment.replyContent) {
      ElMessage.warning('请输入回复的内容')
      return
    }
    data.form.content = comment.replyContent
    data.form.pid = comment.id   // 父级的ID
  } else {  // 直接评论
    if (!data.form.content) {
      ElMessage.warning('请输入评论的内容')
      return
    }
  }
  data.form.userId = data.user.id
  data.form.fid = data.id
  request.post('/comment/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('评论成功')
      data.form = {}
      loadComment()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const loadComment = () => {
  request.get('/comment/selectTotal/' + data.id).then(res => {
    data.commentCount = res.data
  })

  request.get('/comment/selectTree', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      fid: data.id
    }
  }).then(res => {
    if (res.code === '200') {
      data.commentList = res.data?.list || []
      data.total = res.data?.total
      console.log('Updated comment list:', data.commentList);
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadComment()
</script>