import { createRouter, createWebHistory } from "vue-router";


const routes = [
  {
    path: "/shouye",
    name: "shouye",
    component: ()=>import('@/shouye.vue')
  },
  {
    path: "/all",
    name: "all",
    component: ()=>import('@/all.vue'),
    meta: {
      title: "全部内容",
    },
  },
  {
    path: '/denglu',
    name: 'denglu',
    component: () => import('@/denglu.vue')
},
  {
    path: "/",
    redirect: "/shouye", // 访问根路径时重定向到/shouye
  },

{
    path: '/register',
    name: 'register',
    component: () => import('@/zhuce.vue')
},

{
  path: "/shujia",
  name: "shujia",
  component: ()=>import('@/shujia.vue'),
  meta: { title: "书架" },
},

{
  path: "/book/:id",
  name: "book",
  component: ()=>import('@/book.vue'),
  meta: { title: "书籍详情" },
},

{
  path: "/category/:id",
  name: "category",
  component: ()=>import('@/category.vue'),
  meta: { title: "分类" },
},

{
  path: '/novel/:novelId/chapter/:chapterNumber',
  name: 'chapter',
  component: () => import('@/chapter.vue'),
  props: true
},

{
  path: "/recentRead",
  name: 'recentRead',
  component: ()=>import('@/recentRead.vue')
},

{
  path: "/my",
  name: "my",
  component: ()=>import('@/my.vue')
},

{
  path: '/search',
  name: 'search',
  component: () => import('@/search.vue')
},

{
  path: '/novel/:novelId/add-chapter',
  name: 'add-chapter',
  component: () => import('@/addChapter.vue')
},

{
  path: '/create',
  name: 'create',
  component: () => import('@/create.vue'),
  meta: { title: '创作' }
},



];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL), // 使用HTML5历史模式
  routes, // 传入路由配置
});

// 导出路由实例
export default router;
