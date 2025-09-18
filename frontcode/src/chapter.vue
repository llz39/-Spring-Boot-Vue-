<script lang="ts" setup>
import { ref, onMounted, watch, computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import axios from 'axios';



interface Chapter {
    id: number;
    novelId: number;
    title: string;
    content: string;
    chapterNumber: number;
}

const route = useRoute();
const router = useRouter();
const chapterContent = ref('');
const currentChapter = ref<Chapter>({} as Chapter);
const chapters = ref<Chapter[]>([]);

// 获取所有章节列表
const fetchChapters = async () => {
  try {
    const response = await axios.get(`/api/novel/${route.params.novelId}/chapters`);
    chapters.value = response.data.data;
  } catch (error) {
    console.error('获取章节列表失败:', error);
  }
};

// 获取当前章节内容
const fetchCurrentChapter = async () => {
  try {
    const response = await axios.get(`/api/novel/${route.params.novelId}/chapter/${route.params.chapterNumber}`);
    currentChapter.value = response.data.data;
    chapterContent.value = currentChapter.value.content;
  } catch (error) {
    console.error('获取章节内容失败:', error);
  }
};

// 组件加载时初始化数据
onMounted(async () => {
  await fetchChapters();
  await fetchCurrentChapter();
});

// 监听路由参数变化
watch(() => route.params.chapterNumber, async () => {
  await fetchCurrentChapter();
});

// 计算当前章节索引
const currentIndex = computed(() => {
  return chapters.value.findIndex(ch => ch.chapterNumber === currentChapter.value.chapterNumber);
});

// 导航到上一章
const goToPrevChapter = () => {
  if (currentIndex.value > 0) {
    const prevChapterNumber = chapters.value[currentIndex.value - 1].chapterNumber;
    router.push(`/novel/${route.params.novelId}/chapter/${prevChapterNumber}`);
  } else {
    alert('已经是第一章了！');
  }
};

// 导航到下一章
const goToNextChapter = () => {
  if (currentIndex.value < chapters.value.length - 1) {
    const nextChapterNumber = chapters.value[currentIndex.value + 1].chapterNumber;
    router.push(`/novel/${route.params.novelId}/chapter/${nextChapterNumber}`);
  } else {
    alert('已经是最新章节了！');
  }
};


</script>

<template>
  <div style="background-color: #E7E5D9;">
    <div class="chapter-container">
      <h1>{{ currentChapter.title }}</h1>
      <div class="navigation-buttons">
        <button @click="goToPrevChapter">上一章</button>
        <button @click="goToNextChapter">下一章</button>
      </div>
      <div class="content-box">
        <pre>{{ chapterContent }}</pre>
      </div>
    </div>
  </div>
</template>

<style scoped>
.chapter-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
  background-color: #E7E4D8;
  border-radius: 20px;
}

.content-box {
  background: #fff;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  line-height: 1.8;
  font-size: 16px;
  white-space: pre-wrap;
  background-color: #F3EFE6;
}

.navigation-buttons {
  margin: 20px 0;
  display: flex;
  gap: 10px;
  justify-content: center;
}

button {
  padding: 8px 16px;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

button:hover {
  background-color: #45a049;
}

button:active {
  background-color: #3d8b40;
}
</style>