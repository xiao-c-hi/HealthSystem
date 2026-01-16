import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/manager/home' },
    {
      path: '/manager',
      component: () => import('@/views/Manager.vue'),
      children: [
        { path: 'home', meta: { name: '系统首页' }, component: () => import('@/views/manager/Home.vue'),  },
        { path: 'admin', meta: { name: '主账户信息' }, component: () => import('@/views/manager/Admin.vue'), },
        { path: 'notice', meta: { name: '系统公告' }, component: () => import('@/views/manager/Notice.vue'), },
        { path: 'person', meta: { name: '个人资料' }, component: () => import('@/views/manager/Person.vue'), },
        { path: 'password', meta: { name: '修改密码' }, component: () => import('@/views/manager/Password.vue'), },
        { path: 'user', meta: { name: '家庭成员信息' }, component: () => import('@/views/manager/User.vue'), },
        { path: 'bodyRecords', meta: { name: '基本健康数据' }, component: () => import('@/views/manager/BodyRecords.vue'), },
        { path: 'eatingRecords', meta: { name: '食物营养数据' }, component: () => import('@/views/manager/EatingRecords.vue'), },
        { path: 'foodRecords', meta: { name: '饮食记录' }, component: () => import('@/views/manager/FoodRecords.vue'), },
        { path: 'nutritionFunctions', meta: { name: '营养素作用数据' }, component: () => import('@/views/manager/NutritionFunctions .vue'), },
        { path: 'nutritionRecords', meta: { name: '营养素功能数据' }, component: () => import('@/views/manager/NutritionRecords.vue'), },
        { path: 'sportsRecords', meta: { name: '基本运动数据' }, component: () => import('@/views/manager/SportsRecords.vue'), },
        { path: 'forum', meta: { name: '饮食运动日记' }, component: () => import('@/views/manager/Forum.vue'), },
        { path: 'suggest', meta: { name: '营养餐单' }, component: () => import('@/views/manager/Suggest.vue'), },
        { path: 'globalForum', meta: { name: '健康论坛' }, component: () => import('@/views/manager/GlobalForum.vue'), },
        { path: 'forumDetail', meta: { name: '帖子详细信息' }, component: () => import('@/views/manager/ForumDetail.vue'), },
        { path: 'globalSuggest', meta: { name: '营养餐单推荐' }, component: () => import('@/views/manager/GlobalSuggest.vue'), },
        { path: 'suggestDetail', meta: { name: '饮食餐单详细信息' }, component: () => import('@/views/manager/SuggestDetail.vue'), },
        { path: 'comment', meta: { name: '评论信息' }, component: () => import('@/views/manager/Comment.vue'), },
        { path: 'medicalReports', meta: { name: '体检报告' }, component: () => import('@/views/manager/MedicalReports.vue'), },
        { path: 'bodyCompositionChart', meta: { name: '身体指标分析' }, component: () => import('@/views/manager/BodyCompositionChart.vue'), },
        { path: 'dailyNutritionStandard', meta: { name: '每日营养标准' }, component: () => import('@/views/manager/DailyNutrientStandards.vue'), },
        { path: 'nutritionCalculator', meta: { name: '饮食分析' }, component: () => import('@/views/manager/NutritionCalculator.vue'), },
      ]
    },
    {
      path: '/front',
      component: () => import('@/views/Front.vue'),
      children: [
        { path: 'home', component: () => import('@/views/front/Home.vue'),  },
        { path: 'person', component: () => import('@/views/front/Person.vue'),  }
      ]
    },
    { path: '/login', component: () => import('@/views/Login.vue') },
    { path: '/register', component: () => import('@/views/Register.vue') },
    { path: '/404', component: () => import('@/views/404.vue') },
    { path: '/:pathMatch(.*)', redirect: '/404' }
  ]
})

export default router
