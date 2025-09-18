<script lang="ts" setup>
import { useRoute, useRouter } from 'vue-router'
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { ref } from 'vue'

const route = useRoute()
const router = useRouter()

const form = ref({
  title: '',
  content: ''
}) 

const submitChapter = async () => {
  try {
    await axios.post(`/api/novel/${route.params.novelId}/chapters`, form.value)
    ElMessage.success('章节创建成功')
    
    // 刷新页面数据（包括总字数）
    router.push(`/book/${route.params.novelId}`).then(() => {
      window.location.reload() // 强制刷新页面（或改用状态管理）
    })
  } catch (error) {
    ElMessage.error('章节创建失败')
  }
}
</script>

<template>
  <div class="container">
    <el-form :model="form" label-width="80px">
      <el-form-item label="章节标题">
        <el-input v-model="form.title" />
      </el-form-item>
      <el-form-item label="章节内容">
        <el-input 
          v-model="form.content" 
          type="textarea" 
          :rows="20"
          placeholder="请输入章节内容..."
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submitChapter">完成</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>