<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import axios from 'axios'


 
const route = useRoute()
const router = useRouter()
const novels = ref([])

onMounted(async () => {
  try {
    const response = await axios.get(`/api/category/${route.params.id}`)
    novels.value = response.data.data
    console.log(novels.value)
  } catch (error) {
    console.error('获取分类数据失败:', error)
  }
})

const pushToDetail = (item) => {  // 重命名参数
    router.push({
        name: 'book',
        params: { id: item }  // 使用对象解构更清晰
    })
}

</script>

<template>
  <div class="category-container">
    <h2>当前分类: {{ $route.params.id }}</h2>
    <div class="novel-list">
      <div v-for="novel in novels" :key="novel.id" class="novel-item" @click="pushToDetail(novel.id)">
        <img :src="novel.coverUrl" class="cover" />
        <h3>{{ novel.title }}</h3>
        <p>{{ novel.description }}</p>
      </div>
    </div>
  </div>
</template>

<style scoped>
.category-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}
.novel-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}
.novel-item {
  border: 1px solid #eee;
  padding: 15px;
  border-radius: 8px;
}
.cover {
  width: 100%;
  height: 200px;
  object-fit: cover;
  border-radius: 4px;
}
</style>