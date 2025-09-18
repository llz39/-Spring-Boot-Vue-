<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { useRouter} from 'vue-router';

const router = useRouter()
const recentReads = ref([])
const user = ref(JSON.parse(localStorage.getItem('user')))
// console.log(user.value)
const fetchRecentRead = async () => {
  try {
    const res = await axios.get(`/api/reading/getRecent/${user.value.id}`)
    recentReads.value = res.data.data
    console.log(recentReads.value)
  } catch (error) {
    console.error('获取最近阅读失败:', error)
  }
}

const goToBookDetail = (bookId: number) => {
  router.push({
    name: 'book', // 根据实际路由配置调整名称
    params: { id: bookId }
  })
}

onMounted(() => {
  fetchRecentRead()
})
</script>


<template>
  <div>
    <el-row>
    <h1>最近阅读：</h1>
      <el-col 
        v-for="(item, index) in recentReads" 
        :key="index" 
        :span="5"
        @click="goToBookDetail(item.id)" 
        style="cursor: pointer;"
      >
        <div class="book-container">
          <img 
            :src="item.coverUrl" 
            :alt="item.title" 
            class="book-cover"
          >
          <span class="book-title">
            {{ item.title }}
          </span>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.book-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 12px;
  transition: all 0.3s;
}

.book-container:hover {
  transform: translateY(-5px);
}

.book-cover {
  height: 360px;
  width: 250px;
  object-fit: cover;
  border-radius: 8px;
  margin-bottom: 12px;
}

.book-title {
  color: black;
  font-size: 20px;
  text-align: center;
  line-height: 1.4;
  max-width: 250px;
}
</style>
