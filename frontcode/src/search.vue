  <script setup>
  import { ref, onMounted } from 'vue'
  import { useRoute, useRouter } from 'vue-router'
  import axios from 'axios'

  const route = useRoute()
  const router = useRouter()
  const keyword = ref(route.query.keyword || '')
  const results = ref([])
  const loading = ref(true)


  onMounted(async () => {
    try {
      const response = await axios.get('/api/novel/search', {
        params: { keyword: keyword.value }
      })
      results.value = response.data.data
    } catch (error) {
      console.error('搜索失败:', error)
    } finally {
      loading.value = false
    }
  })

  const goToBook = (id) => {
    router.push({ name: 'book', params: { id } })
  }


</script>

  
<template>
  <div class="search-container">
    <h2>搜索结果："{{ keyword }}"</h2>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else>
      <div v-for="item in results" :key="item.id" class="result-item" @click="goToBook(item.id)">
        <img :src="item.coverUrl || '/default-cover.png'" class="book-cover" />
        <div class="info">
          <h3>{{ item.title }}</h3>
          <p class="author">作者：{{ item.authorId }}</p>
        </div>
      </div>
      <div v-if="results.length === 0" class="no-result">
        未找到相关作品
      </div>
    </div>
  </div>

</template>


<style scoped>
.search-container {
  max-width: 1200px;
  margin: 20px auto;
  padding: 20px;
}

.result-item {
  display: flex;
  align-items: center;
  margin: 20px 0;
  padding: 15px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.book-cover {
  width: 100px;
  height: 140px;
  object-fit: cover;
  margin-right: 20px;
  cursor: pointer;
}

.info h3 {
  color: #333;
  font-size: 20px;
  margin-bottom: 8px;
  cursor: pointer;
}

.info h3:hover {
  color: #007bff;
}

.author {
  color: #666;
  font-size: 14px;
}

.loading {
  text-align: center;
  padding: 40px;
  color: #999;
}

.no-result {
  text-align: center;
  padding: 40px;
  color: #999;
}

.tts-player {
  position: fixed;
  bottom: 20px;
  right: 20px;
  background: white;
  padding: 10px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  z-index: 9999;
}

.result-item .el-button {
  margin-left: 10px;
  vertical-align: middle;
}
</style>