<script lang="ts" setup>
import axios from 'axios';
import { ref } from 'vue';

const coverUrl = ref('');
const novelTitle = ref('') // 书名输入框绑定
const userId = ref(0)      // 从登录状态获取或通过props传入


const handleCoverSuccess = (response) => {
    if (response.code === 200) {
        coverUrl.value = response.data;
    }
};

// 提交时携带封面URL
const submitNovel = async () => {
    await axios.post('/api/novel/addnovel', {
        title: novelTitle.value,
        authorid: userId.value,
        coverUrl: coverUrl.value
    });
};
</script>

<template>
    <el-upload action="/api/novel/uploadCover" :show-file-list="false" :on-success="handleCoverSuccess">
        <el-button type="primary">点击上传封面</el-button>
    </el-upload>
</template>