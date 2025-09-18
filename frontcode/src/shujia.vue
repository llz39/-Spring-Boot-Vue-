<script lang="ts" setup>
import axios from 'axios'
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'



const router = useRouter()
const user = ref(JSON.parse(localStorage.getItem('user')))
console.log(user.value)
const owninformation = ref([
    {
        image: '/首页.png',
        text: '我的首页',
        routename: 'my'
    },
    {
        image: '/书架.png',
        text: '我的书架',
        routename: 'shujia'
    },
    {
        image: '/书.png',
        text: '最近阅读',
        routename: 'recentRead'
    }
])

const handleInformationClick = (routename: string) => {
    console.log(routename);
    if (routename) {
        router.push({ name: routename });
    }
};

const logout = () => {
    localStorage.removeItem('user')
    user.value = null
    router.push({ name: 'denglu' })
}

const pushToshouye = () => {
    router.push({ name: 'shouye' })
}

const pushToSetting = () => {
    router.push({ name: 'setting' })
}

onMounted(async () => {
    if (!user.value) return;
    try {
        const response = await axios.get('/api/novel/favorites', {
            params: { userId: user.value.id }
        });
        console.log(response.data.data)

        tableData.value = response.data.data.map(item => ({
            id: item.id,
            bookname: item.title,
            author: item.authorId,
            createtime: item.createTime
        }));
    } catch (error) {
        console.error('获取书架失败:', error);
    }
});

const tableData = ref<Array<{
    id: number
    bookname: string
    author: string
    createtime: string
}>>([])

const deleteBook = async (favoriteId: number) => {
    try {
        const userId = user.value.id;
        await axios.delete(`/api/novel/favorite/${favoriteId}?userId=${userId}`);
        tableData.value = tableData.value.filter(item => item.id !== favoriteId);
    } catch (error) {
        console.error('删除失败:', error);
    }
};




</script>

<template>
    <el-col>
        <div
            style="width: 100%;height:68px;background-color: #3E3D43;display: flex; align-items: center;justify-content: center;flex-direction: column;">
            <el-row justify="space-around">
                <el-row>
                    <img src="/起点中文网.png" alt="起点中文网" style="height: 45px;width: 45px;"><span
                        style="font-size: 30px;color: white;margin-right: 100px;">个人中心</span>
                </el-row>
                <el-row style="display: flex;align-items: center;justify-content: center;">
                    <el-button v-for="(infor, index) in owninformation" class="myinformation"
                        @click="handleInformationClick(infor.routename)">
                        <img :src="infor.image" :alt="infor.text + '图标'"
                            style="height: 32px;width: 32px;margin-right: 10px;">
                        <span>{{ infor.text }}</span>
                    </el-button>
                    <el-button class="myinformation" @click="pushToshouye">
                        <span>起点首页</span>
                    </el-button>
                    <el-dropdown placement="bottom-start">
                        <el-button class="myinformation">
                            <img :src="user.avatar" alt="用户头像" style="width: 20px;height: 20px;border-radius: 50px;">
                            {{ user.nickname }}
                        </el-button>
                        <template #dropdown>
                            <el-dropdown-item><span>充值</span></el-dropdown-item>
                            <el-dropdown-item @click="pushToSetting"><span>个人设置</span></el-dropdown-item>
                            <el-dropdown-item @click="logout"><span>退出登录</span></el-dropdown-item>
                        </template>
                    </el-dropdown>
                </el-row>
            </el-row>
        </div>
        <el-col style="width: 70%;display: flex;justify-content: center;margin-left: 15%;margin-top: 20px;">
            <el-button style="margin-top: 5px;">
                默认分组<img src="/添加.png" alt="添加" style="margin-left: 10px;">
            </el-button>
            <el-col style="margin-left: 20px;">
                <el-text>默认分组</el-text>
                <el-table :data="tableData" empty-text="快去收藏书籍吧！">
                    <el-table-column prop="bookname" label="书名" width="400" />
                    <el-table-column prop="author" label="用户" width="180" />
                    <el-table-column prop="createtime" label="更新时间" />
                    <el-table-column label="操作" width="120">
                        <template #default="scope">
                            <el-button @click="deleteBook(scope.row.id)" type="danger" text>
                                <img src="/删除.png" alt="删除" style="width: 20px; height: 20px;" />
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>
            </el-col>
        </el-col>
    </el-col>
</template>

<style scoped>
.myinformation {
    display: flex;
    align-items: center;
    justify-content: center;
    color: white;
    font-size: 20px;
    margin-right: 35px;
    background-color: #3E3D43;
    border-width: 0px;
}
</style>