<template>
  <div class="login-container">
    <div style="text-align: center;position: fixed;top: 100px;font-size: 30px;color: black;font-weight: bold">个人健康管理系统</div>
    <div class="login-box" style="position: relative">
      <div style="font-weight: bold; font-size: 24px; text-align: center; margin-bottom: 30px; color: #1450aa">欢 迎 登 录</div>
      <el-form ref="formRef" :model="data.form" :rules="data.rules">
        <el-form-item prop="username">
          <el-input :prefix-icon="User" size="large" v-model="data.form.username" placeholder="请输入账号"></el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input show-password :prefix-icon="Lock" size="large" v-model="data.form.password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item prop="role">
          <el-select size="large" v-model="data.form.role">
            <el-option value="ADMIN" label="主账号"></el-option>
            <el-option value="USER" label="家庭成员"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button size="large" type="primary" style="width: 100%" @click="login">登 录</el-button>
        </el-form-item>
        <div style="text-align: right">
          还没有账号？请 <a href="/register">注册</a>
        </div>
      </el-form>
    </div>
    <el-dialog title="注意" v-model="data.dialogVisible" :show-close="false" width="40%" :close-on-click-modal="false" destroy-on-close>
      <div style="font-size: 16px; line-height: 26px; margin-bottom: 20px; text-align: justify">
        随着健康中国国家战略持续深化，“健康中国，你我同行”已经拉开了序幕。随着现代人生活节奏加快、压力普遍过大以及不良的生活方式，慢性非遗传性疾病（例如:糖尿病、高血压、冠心病、脑卒中、癌症...等）
        这一大类无法彻底治愈的疾病逐渐年轻化，严重影响人们的生活质量和对美好生活的体验感受。这些疾病的形成主要是由我们平时的生活方式（阳光、空气、水、营养、运动、睡眠、情绪）和三餐饮食造成的。
        因此，健康的生活方式+均衡的营养供给，才能够唤醒人体免疫系统的自我修复能力，给与细胞充足的能量和营养支持。健康中国目标的达成需要每个人的责任和参与，并鼓励我们从现在开始采取行动，为自己的健康
        和家人的健康做出贡献。
      </div>
      <div style="margin-top: 10px; font-size: 16px; color: #000">
        本系统主要通过为注册用户提供个人健康和营养的管理功能，帮助用户做好营养、运动的全面均衡管理。
      </div>
      <div style="margin-top: 5px; font-size: 16px"></div>
      <template #footer>
    <span class="dialog-footer">
      <el-button type="primary" @click="data.dialogVisible=false">我已知晓</el-button>
    </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import { User, Lock } from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

const data = reactive({
  dialogVisible: true,
  form: { role: 'ADMIN' },
  rules: {
    username: [
      { required: true, message: '请输入账号', trigger: 'blur' }
    ],
    password: [
      { required: true, message: '请输入密码', trigger: 'blur' }
    ]
  }
})

const formRef = ref()

const login = () => {
  formRef.value.validate(valid => {
    if (valid) { // 表示表单校验通过
      request.post('/login', data.form).then(res => {
        if (res.code === '200') {
          ElMessage.success('登录成功')
          // 存储用户信息到浏览器的缓存
          localStorage.setItem('xm-user', JSON.stringify(res.data))
          router.push('/manager/home')
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  overflow: hidden;
  display: flex;
  justify-content: center;
  align-items: center;
  background-image: url("@/assets/imgs/background.png");
  background-size: cover;
}
.login-box {
  width: 350px;
  padding: 30px;
  border-radius: 5px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
  background-color: rgba(255, 255, 255, 0.5);
}
</style>