<script lang="ts" setup>
import { useRouter, useRoute } from 'vue-router';
import { computed, onMounted, reactive, ref } from 'vue'
import axios from 'axios';
import { chunk } from 'lodash-es'
import { dayjs, ElMessage } from 'element-plus';



const novel = reactive({
    form: {
        id: 0,
        title: '',
        coverUrl: '',
        description: '',
        authorUrl: '',
        authorId: 0,
        updateTime: '',
        createTime: '',
        wordCount: 0,
    }
})

interface Chapter {
    chapterNumber: number
    title: string
}

interface Comment {
    id: number
    userId: number
    content: string
    createTime: string
    nickname: string
    avatar: string
}

const recentReads = ref([])
const newComment = ref('')
const commentList = ref<Comment[]>([])
const router = useRouter()
const route = useRoute()
const user = ref(JSON.parse(localStorage.getItem('user')))
console.log(user.value)
const chapters = ref<Chapter[]>([])




const chunkedChapters = computed(() => {
    return chunk(chapters.value, Math.ceil(chapters.value.length / 3))
})

const fetchChapters = async () => {
    try {
        const response = await axios.get(`/api/novel/${route.params.id}/chapters`);
        chapters.value = response.data.data;
    } catch (error) {
        console.error('获取章节失败:', error);
    }
}


const fetchNovel = async () => {
    try {
        const response = await axios.get(`/api/novel/getnovel/${route.params.id}`);
        novel.form = response.data.data;
        console.log(novel.form)
    } catch (error) {
        console.error('无法获取小说详情:', error);
        ElMessage.error('加载小说信息失败');
    }
};

onMounted(async () => {
    await fetchNovel();
    await fetchChapters();
});


const addToFavorite = async () => {
    if (!user.value) {
        ElMessage.warning('请先登录');
        return;
    }
    try {
        const response = await axios.post('/api/novel/addfavorite', {
            userId: user.value.id,
            novelId: novel.form.id
        });
        if (response.data.code === 200) {
            ElMessage.success('已加入书架');
        } else {
            ElMessage.error(response.data.msg || '操作失败');
        }
    } catch (error) {
        ElMessage.error('加入书架失败');
    }
};

const deleteNovel = async () => {
    try {
        if (!confirm('确定要下架该小说吗？')) return

        const response = await axios.delete(`/api/novel/deleteNovel?id=${novel.form.id}`)
        if (response.data.code === 200) {
            ElMessage.success('下架成功')
            router.push({ name: 'shouye' }) // 跳转回首页
        } else {
            ElMessage.error(response.data.msg || '操作失败')
        }
    } catch (error) {
        console.error('下架失败:', error)
        ElMessage.error('下架失败，请稍后重试')
    }
}



const pushToshouye = () => {
    router.push({ name: 'shouye' })
}

const pushToShujia = () => {
    router.push({ name: 'shujia' })
}

const logout = () => {
    localStorage.removeItem('user')
    user.value = null
    router.push({ name: 'denglu' })
}

const goToChapter = (chapterNumber: number,id:number) => {
    axios.post(`/api/reading/record/${id}/${route.params.id}`)
    console.log(recentReads.value)
    router.push({
        name: 'chapter',
        params: {
            novelId: route.params.id,
            chapterNumber: chapterNumber
        }
    });
};

const pushToAddChapter = () => {
    router.push({
        name: 'add-chapter',
        params: {
            novelId: route.params.id
        }
    })
}

const fetchComments = async () => {
    try {
        const res = await axios.get(`/api/comment/${route.params.id}/comments`);
        commentList.value = res.data.data;
    } catch (err) {
        ElMessage.error('获取评论失败');
    }
}

// 提交评论
const submitComment = async () => {
    if (!user.value) return ElMessage.warning('请先登录');
    try {
        await axios.post(`/api/comment/${route.params.id}/add`, {
            content: newComment.value,
            userId: user.value.id // 从本地存储获取用户ID
        });
        ElMessage.success('评论成功');
        newComment.value = '';
        await fetchComments();
    } catch (err) {
        ElMessage.error('评论失败');
    }
}

// 删除评论
const deleteComment = async (commentId: number) => {
    try {
        await axios.delete(`/api/comment/delete/${commentId}`, {
            params: { userId: user.value.id }
        });
        ElMessage.success('删除成功');
        await fetchComments();
    } catch (err) {
        ElMessage.error('删除失败');
    }
}

// 时间格式化
const formatTime = (timeStr: string) => {
    return new Date(timeStr).toLocaleString()
}

const pushToMy = () => {
    router.push({ name: 'my' })
}

const pushToSetting = () => {
    router.push({ name: 'setting' })
}



onMounted(() => {
    fetchComments()
})


</script>

<template>
    <el-scrollbar>
        <el-col style="width: 100%;height: 100%;background-color: #EFE9E3;">
            <el-row style="margin-bottom: 30px;">
                <el-button
                    style="color: #E23640;font-family: 宋体;font-size: 30px;font-weight:bolder;margin-left: 150px;background-color:#EFE9E3;border-width: 0px;"
                    @click="pushToshouye">起 点 中 文 网</el-button>
                <el-dropdown placement="bottom-start">
                    <el-button class="myinformation" @click="pushToMy">{{ user.nickname }}</el-button>
                    <template #dropdown>
                        <el-dropdown-item><span>充值</span></el-dropdown-item>
                        <el-dropdown-item @click="pushToSetting"><span>个人设置</span></el-dropdown-item>
                        <el-dropdown-item @click="logout"><span>退出登录</span></el-dropdown-item>
                    </template>
                </el-dropdown>
                <span>|</span>
                <el-button class="myshujia" @click="pushToShujia">
                    <img src="/书架.png" alt="我的书架">
                    <span>我的书架</span>
                </el-button>
            </el-row>
            <el-row
                style="width: 70%;margin-left: 15%;border-radius: 15px;background-color:white;margin-bottom: 30px;height: 400px;align-items: center;">
                <img :src="novel.form.coverUrl" alt="封面"
                    style="width: 250px;height: 360px;border-radius: 20px;margin: 10px;">
                <el-row style="margin-left: 20px;align-items: center;width: 300px;">
                    <el-col>
                        <h1 style="width:150px;">{{ novel.form.title }}</h1>
                        <div style="width: 100px;">
                            <span style="margin-right: 20px;">作者ID:{{ novel.form.authorId }}</span>
                        </div>
                        <span>更新时间:{{ novel.form.updateTime }}</span>
                        <div style="margin-bottom: 50px;width: 200px;">
                            <el-button @click="goToChapter(1,user.id)">
                                开始阅读
                            </el-button>
                            <el-button @click="addToFavorite">
                                加入书架
                            </el-button>
                        </div>
                    </el-col>
                </el-row>

                <div
                    style="display: flex;flex-direction: column;justify-content: center;align-items: center;margin-left: 200px;">
                    <img :src="novel.form.authorUrl" alt="作者头像" style="width: 100px;height: 100px;border-radius: 50px;">
                    <span>{{ novel.form.authorId }}</span>
                </div>
                <el-button style="margin-left: 100px;" v-if="user?.role === 'ADMIN'" @click="deleteNovel">
                    下架
                </el-button>
            </el-row>
            <div
                style="width: 70%;margin-left: 15%;border-radius: 15px;background-color:white;margin-bottom: 30px;display: flex;">
                <div
                    style="width: 50%;border-radius: 15px;background-color:white;margin-bottom: 30px;display: flex;flex-direction: column;">
                    <span style="font-size: 30px;font-weight: 700;margin: 20px;">作品简介</span>
                    <span style="margin-bottom: 30px;margin-left: 20px;">{{ novel.form.description }}</span>
                </div>
                <div class="comment-section">
                    <h3>评论区</h3>

                    <!-- 发表评论区域 -->
                    <div v-if="user" class="comment-input">
                        <el-input v-model="newComment" placeholder="输入您的评论..." type="textarea" :rows="3" maxlength="200"
                            show-word-limit></el-input>
                        <el-button type="primary" @click="submitComment" :disabled="!newComment.trim()">发表评论</el-button>
                    </div>

                    <!-- 评论列表 -->
                    <div class="comment-list">
                        <div v-for="comment in commentList" :key="comment.id" class="comment-item">
                            <div class="user-info">
                                <img :src="comment.avatar || '/default-avatar.png'" class="avatar" />
                                <span class="nickname">{{ comment.nickname }}</span>
                            </div>

                            <div class="comment-content">
                                <div class="metadata">
                                    <span class="time">{{ formatTime(comment.createTime) }}</span>
                                    <el-button v-if="user && (user.role === 'ADMIN' || user.id === comment.userId)"
                                        @click="deleteComment(comment.id)" type="danger" size="mini">
                                        <img src="/删除.png" alt="删除评论"></el-button>
                                </div>
                                <p class="content-text">{{ comment.content }}</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <el-col style="width: 70%;margin-left: 15%;border-radius: 15px;background-color:white;margin-bottom: 30px;">
                <el-row>
                    <span style="font-size: 30px;font-weight: 700;margin: 20px;">目录</span>
                    <el-button style="margin: 25px;" v-if="user?.id === novel.form.authorId" @click="pushToAddChapter">
                        添加章节
                    </el-button>
                </el-row>
                <el-card class="box-card">
                    <el-row :gutter="40">
                        <el-col v-for="(col, index) in chunkedChapters" :key="index" :span="8">
                            <el-button v-for="(chapter, i) in col" :key="i" @click="goToChapter(chapter.chapterNumber,user.id)">
                                {{ chapter.title }}
                            </el-button>
                        </el-col>
                    </el-row>
                </el-card>
            </el-col>
            <el-row style="width: 100%;height: 200px;background-color: #EFE9E3;"></el-row>
        </el-col>
    </el-scrollbar>
</template>

<style scoped>
.myinformation {
    display: flex;
    align-items: center;
    justify-content: center;
    color: #827A6F;
    font-size: 20px;
    margin-right: 15px;
    margin-left: 900px;
    background-color: #EFE9E3;
    border-width: 0px;
}

.myinformation:hover {
    border: none !important;
}

.myinformation:focus {
    outline: none;
}

.myshujia {
    display: flex;
    align-items: center;
    justify-content: center;
    color: #827A6F;
    font-size: 20px;
    margin-right: 35px;
    margin-left: 15px;
    background-color: #EFE9E3;
    border-width: 0px;
}

.myshujia:hover {
    border: none !important;
}

.myshujia:focus {
    outline: none;
}

.comment-section {
    padding: 20px;
    background: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.comment-input {
    margin-bottom: 30px;
}

.comment-input .el-button {
    margin-top: 10px;
    float: right;
}

.comment-list {
    border-top: 1px solid #eee;
    padding-top: 20px;
}

.comment-item {
    display: flex;
    margin: 15px 0;
    padding: 15px;
    background: #f8f9fa;
    border-radius: 6px;
}

.user-info {
    display: flex;
    flex-direction: column;
    width: 120px;
    align-items: center;
    justify-content: center;
}

.avatar {
    width: 60px;
    height: 60px;
    border-radius: 50%;
    margin-bottom: 8px;
}

.nickname {
    font-size: 14px;
    color: #666;
    word-break: break-all;
}

.comment-content {
    flex: 1;
    margin-left: 20px;
}

.metadata {
    display: flex;
    justify-content: space-between;
    margin-bottom: 8px;
}

.time {
    color: #999;
    font-size: 12px;
}

.content-text {
    margin: 0;
    font-size: 14px;
    line-height: 1.6;
    color: #333;
}
</style>