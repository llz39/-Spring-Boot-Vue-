<script lang="ts" setup>
import { ref, reactive } from 'vue'
import axios from 'axios'
import { ElMessage } from 'element-plus'

// 表单数据
const user = ref(JSON.parse(localStorage.getItem('user')))
console.log(user.value)
const form = reactive({
    title: '',
    categoryId: null,
    authorId: user.value.id,
    avatarUrl: user.value.avatar,
    description: '',
})
console.log(form)

// 分类选项
const categories = ref([
    { id: 1, name: '玄幻' },
    { id: 2, name: '仙侠' },
    { id: 3, name: '都市' },
    { id: 4, name: '历史' },
    { id: 5, name: '科幻' },
    { id: 6, name: '游戏' },
    { id: 7, name: '奇幻' },
    { id: 8, name: '武侠' },
    { id: 9, name: '体育' },
    { id: 10, name: '军事' },
    { id: 11, name: '轻小说' },
    { id: 12, name: '悬疑' },
    { id: 13, name: '现实' },
    { id: 14, name: '诸天无限' }
])

// 封面预览
const previewUrl = ref('')
const coverName = ref('')
let coverFile: File | null = null

const handleCoverChange = (file: any) => {
    coverFile = file.raw
    previewUrl.value = URL.createObjectURL(file.raw)
    coverName.value = file.name
}

const submitForm = async () => {
    if (!form.title) {
        return ElMessage.error('请输入书名')
    }
    if (!form.categoryId) {
        return ElMessage.error('请选择分类')
    }
    if (!form.authorId) {
        return ElMessage.error('请输入作者ID')
    }

    const formData = new FormData()
    formData.append('title', form.title)
    formData.append('categoryId', form.categoryId)
    formData.append('authorId', form.authorId)
    formData.append('description', form.description)
    formData.append('authorUrl', user.value.avatar)
    if (coverFile) {
        formData.append('cover', coverFile)
    }

    try {
        const res = await axios.post('/api/novel/createnovel', formData, {
            headers: { 'Content-Type': 'multipart/form-data' }
        })

        if (res.data.code === 200) {
            ElMessage.success('创建成功')
            setTimeout(() => {
                window.location.href = '/shouye'
            }, 1500)
        }
    } catch (error) {
        ElMessage.error('创建失败：' + error.response?.data?.msg)
    }
}
</script>



<template>
    <div class="create-container">
        <el-form :model="form" label-width="100px" class="form-container">
            <el-form-item label="书名" required>
                <el-input v-model="form.title" placeholder="请输入书名" style="width: 300px" />
            </el-form-item>

            <el-form-item label="分类" required>
                <el-select v-model="form.categoryId" placeholder="请选择分类">
                    <el-option v-for="category in categories" :key="category.id" :label="category.name"
                        :value="category.id" />
                </el-select>
            </el-form-item>

            <el-form-item label="作者昵称" required>
                {{ user.nickname}}
            </el-form-item>

            <el-form-item label="作者ID" required>
                {{ user.id }}
            </el-form-item>

            <el-form-item label="简介">
                <el-input v-model="form.description" type="textarea" :rows="4" placeholder="请输入小说简介"
                    style="width: 80%" />
            </el-form-item>

            <el-form-item label="封面">
                <el-upload class="cover-upload" action="#" :auto-upload="false" :on-change="handleCoverChange"
                    :show-file-list="false">
                    <el-button type="primary">点击上传封面</el-button>
                    <div v-if="previewUrl" class="preview-container">
                        <img :src="previewUrl" class="cover-preview" />
                        <div class="file-name">{{ coverName }}</div>
                    </div>
                </el-upload>
            </el-form-item>

            <el-form-item>
                <el-button type="primary" @click="submitForm">立即创建</el-button>
                <el-button @click="$router.go(-1)">返回</el-button>
            </el-form-item>
        </el-form>
    </div>
</template>



<style scoped>
.create-container {
    max-width: 800px;
    margin: 40px auto;
    padding: 30px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
    border-radius: 8px;
}

.cover-upload {
    margin-top: 10px;
}

.cover-preview {
    max-width: 200px;
    max-height: 300px;
    margin-top: 10px;
    border-radius: 4px;
}

.preview-container {
    margin-top: 10px;
}

.file-name {
    color: #666;
    font-size: 12px;
    margin-top: 5px;
}
</style>