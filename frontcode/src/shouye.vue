<script lang="ts" setup>
import { ref, computed, onMounted, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import useButtons from '@/composables/useButtons'
import axios from 'axios'
import { ElMessage } from 'element-plus'

interface Novel {
    id: number
    title: string
    coverUrl: string
    authorId: number
    categoryId: number
}



const route = useRoute()
const router = useRouter()
const user = ref(JSON.parse(localStorage.getItem('user')))
// console.log(user)
const pushToAll = () => {
    router.push(
        {
            name: 'all'
        }
    )
}

const pushToshouye = () => {
    router.push(
        {
            name: 'shouye'
        }
    )
}

const choosePush = () => {
    if (user.value) {
        router.push({ name: 'shujia' })
    } else {
        router.push(
            {
                name: 'denglu'
            }
        )
    }
}

const logout = () => {
    localStorage.removeItem('user')
    user.value = null
    router.push({ name: 'denglu' })
}
const input = ref('')
const { buttons } = useButtons()
const category = ref([])

const fetchCategory = async () => {
    try {
        const response = await axios.get(`/api/category/${route.params.id}`);
        category.value = response.data.data;
        console.log(category.value)
    } catch (error) {
        console.error('无法获取小说详情:', error);
        // ElMessage.error('加载小说信息失败');
    }
};

onMounted(async () => {
    await fetchCategory();
});

// 添加分类跳转方法
const pushToCategory = (categoryId) => {
    router.push({
        name: 'category',
        params: { id: categoryId }
    })
}

const buttons1 = ref([
    {
        image: '玄幻.png',
        text: '玄幻',
        categoryId: 1
    },
    {
        image: '武侠.png',
        text: '武侠',
        categoryId: 8
    },
    {
        image: '都市.png',
        text: '都市',
        categoryId: 3
    },
    {
        image: '军事.png',
        text: '军事',
        categoryId: 10
    },
    {
        image: '科幻.png',
        text: '科幻',
        categoryId: 5
    },
    {
        image: '历史.png',
        text: '历史',
        categoryId: 4
    },
    {
        image: '轻小说.png',
        text: '轻小说',
        categoryId: 11
    }
])

const buttons2 = ref([
    {
        image: '体育.png',
        text: '体育',
        categoryId: 9
    },
    {
        image: '仙侠.png',
        text: '仙侠',
        categoryId: 2
    },
    {
        image: '现实.png',
        text: '现实',
        categoryId: 13
    },
    {
        image: '悬疑.png',
        text: '悬疑',
        categoryId: 12
    },
    {
        image: '游戏.png',
        text: '游戏',
        categoryId: 6
    },
    {
        image: '诸天无限.png',
        text: '诸天无限',
        categoryId: 14
    },
    {
        image: '奇幻.png',
        text: '奇幻',
        categoryId: 7
    }
])



const search = () => {
    if (input.value.trim()) {
        router.push({
            name: 'search',
            query: { keyword: input.value.trim() }
        })
    }
}

const images = ref([
    {
        image: '万机神.png',
        bookId: 1
    },
    {
        image: '虎贲郎.png',
        bookId: 2
    },
    {
        image: '永恶长夜.png',
        bookId: 3
    },
    {
        image: '被认为神.png',
        bookId: 4
    }
])

const pushToBook = (item) => {  // 重命名参数
    router.push({
        name: 'book',
        params: { id: item.bookId }  // 使用对象解构更清晰
    })
}

const pushToSetting = () => {  // 重命名参数
    router.push({
        name: 'setting'
    })
}

const novels = ref<Novel[]>([])

onMounted(async () => {
    try {
        const response = await axios.get('http://localhost:8080/api/novel/getnovel')
        novels.value = response.data.data
    } catch (error) {
        console.error('获取小说数据失败:', error)
    }
})

const pushToHot = (item) => {  // 重命名参数
    router.push({
        name: 'book',
        params: { id: item.id }  // 使用对象解构更清晰
    })
}

// 新增响应式数据
const recommendNovels = ref<Novel[]>([])
const recommendLoading = ref(false)

// 新增获取推荐方法
const fetchRecommendations = async () => {
  if (!user.value) return
  recommendLoading.value = true
  try {
    const res = await axios.get(`/api/reading/recommend/${user.value.id}`)
    recommendNovels.value = res.data.data
  } catch (error) {
    console.error('获取推荐失败:', error)
  } finally {
    recommendLoading.value = false
  }
}

// 新增分类映射方法
const getCategoryName = (id: number) => {
  const category = buttons1.value.concat(buttons2.value)
    .find(b => b.categoryId === id)
  return category ? category.text : '未知分类'
}

// 在onMounted中调用
onMounted(async () => {
  await fetchCategory()
  if (user.value) {
    await fetchRecommendations()
  }
})


</script>

<template>
    <el-row>
        <el-col :span="3"></el-col>

        <el-button style="border-color: white;height: 98px;width: 286px;" @click="pushToshouye">
            <img src="/起点.png" alt="起点中文网">
        </el-button>

        <el-col :span="3"></el-col>
        <el-row type="flex" justify="center" align="middle">
            <el-input v-model="input" @keyup.enter="search" style="width: 240px" placeholder="请输入书名" />
            <el-button type="primary" @click="search">
                <img src="/搜索.png" alt="搜索">
            </el-button>
        </el-row>

        <el-col :span="3"></el-col>
        <div class="head">
            <el-dropdown placement="bottom-start">

                <el-button type="flex" justify="center" align="middle" @click="choosePush">
                    <img src="/书.png" alt="书架">
                    <span>{{ user ? user.nickname : '我的书架' }}</span>
                </el-button>

                <template #dropdown>
                    <el-dropdown-item><span>个人中心</span></el-dropdown-item>
                    <el-dropdown-item @click="pushToSetting"><span>设置</span></el-dropdown-item>
                    <el-dropdown-item @click="logout"><span>退出登录</span></el-dropdown-item>
                </template>
            </el-dropdown>
            <el-button v-if="user?.role === 'AUTHOR'" style="margin-left: 10px;" @click="$router.push('/create')">
                创作小说
            </el-button>
        </div>
        <el-col :span="3"></el-col>
    </el-row><!-- 第一行 -->

    <el-row>
        <el-col :span="3"></el-col>
        <div style="background-color: black;width: 75%;height: 50px;" class="bookfenlei">
            <img src="/分类.png" alt="分类">
            <span style="color: white;font-size: 25px;padding-right: 30px;  ">作品分类</span>
            <el-row v-for="(btn, index) in buttons" :key="btn.id">
                <button @click="btn.clickHandler" class="fenlei">
                    <span class="button-text">{{ btn.text }}</span>
                </button>
            </el-row>
        </div>

    </el-row> <!-- 第二行 -->

    <el-row>
        <el-col :span="3"></el-col>
        <el-col :span="1">
            <el-row v-for="(btn, index) in buttons1" :key="index">
                <button style="width: 70.47px;" @click="pushToCategory(btn.categoryId)">
                    <div class="image-box">
                        <!-- 动态绑定图片路径 -->
                        <img :src="btn.image" :alt="btn.text + '图标'" class="button-image">
                    </div>
                    <div class="text-box">
                        <span class="button-text">{{ btn.text }}</span>
                    </div>
                </button>
            </el-row>
        </el-col>

        <el-col :span="1">
            <el-row v-for="(btn, index) in buttons2" :key="index">
                <button style="width: 70.47px;" @click="pushToCategory(btn.categoryId)">
                    <div class="image-box">
                        <!-- 动态绑定图片路径 -->
                        <img :src="btn.image" :alt="btn.text + '图标'" class="button-image">
                    </div>
                    <div class="text-box">
                        <span class="button-text">{{ btn.text }}</span>
                    </div>
                </button>
            </el-row>
        </el-col>

        <div class="block text-center" style="margin: 20px;">
            <el-carousel style="width: 1024px;height: 375px;">
                <el-carousel-item v-for="(img, index) in images" :key="index">
                    <img :src="img.image" alt=img.image @click="pushToBook(img)">
                </el-carousel-item>
            </el-carousel>
            <el-row v-if="user" style="margin: 30px 15%">
                <h2 style="margin-bottom: 20px;">猜你喜欢</h2>
                <div v-loading="recommendLoading">
                    <el-row :gutter="20" v-if="recommendNovels.length > 0">
                        <el-col v-for="novel in recommendNovels" :key="novel.id" :span="6" @click="pushToHot(novel)">
                            <div class="recommend-card">
                                <img :src="novel.coverUrl" class="recommend-cover" alt="推荐封面">
                                <div class="recommend-info">
                                    <h4>{{ novel.title }}</h4>
                                    <p class="author">作者ID: {{ novel.authorId }}</p>
                                    <p class="category">分类: {{ getCategoryName(novel.categoryId) }}</p>
                                </div>
                            </div>
                        </el-col>
                    </el-row>
                    <div v-else style="padding: 20px; color: #666">
                        暂无推荐，快去阅读更多小说吧！
                    </div>
                </div>
            </el-row>
        </div>
    </el-row><!--第三行-->

    <el-row :gutter="20" style="margin-top: 30px;width: 70%;margin-left: 15%;">
        <el-col :span="8" v-for="novel in novels" :key="novel.id" style="margin-bottom: 20px; padding: 0 15px;">
            <div class="novel-card" @click="pushToHot(novel)">
                <img :src="novel.coverUrl || '/placeholder.jpg'" class="cover-image" :alt="novel.title">
                <div class="novel-info">
                    <h3>{{ novel.title }}</h3>
                    <p>作者ID: {{ novel.authorId }}</p>
                </div>
            </div>
        </el-col>
    </el-row>

</template>


<style scoped>
.head {
    display: flex;
    justify-content: center;
    /* 水平居中 */
    align-items: center;
    /* 垂直居中 */
}

.bookfenlei {
    background-color: black;
    width: 75%;
    height: 50px;
    display: flex;
    align-items: center;
    padding: 0 15px;
}

.button-container {
    flex: 1;
    display: flex;
    margin-left: 20px;
}

.fenlei {
    padding-left: 30px;
    padding-right: 30px;
    background-color: black;
    color: white;
    border-color: black;
    font-size: 20px;
}

.fenlei:hover {
    background-color: #252428;
}

.novel-card {
    border: 1px solid #ebeef5;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, .1);
    transition: transform 0.3s;
}

.novel-card:hover {
    transform: translateY(-5px);
}

.cover-image {
    width: 100%;
    height: 300px;
    object-fit: cover;
    border-bottom: 1px solid #eee;
}

.novel-info {
    padding: 15px;
    text-align: center;
}

.novel-info h3 {
    margin: 10px 0;
    font-size: 18px;
    color: #333;
}

.novel-info p {
    color: #666;
    font-size: 14px;
}

.recommend-card {
  background: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  transition: transform 0.3s;
  cursor: pointer;
}

.recommend-card:hover {
  transform: translateY(-5px);
}

.recommend-cover {
  width: 100%;
  height: 200px;
  object-fit: cover;
  border-bottom: 1px solid #eee;
}

.recommend-info {
  padding: 15px;
}

.recommend-info h4 {
  margin: 0 0 10px;
  color: #333;
  font-size: 14px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.recommend-info .author {
  color: #666;
  font-size: 12px;
  margin: 5px 0;
}

.recommend-info .category {
  color: #E23640;
  font-size: 12px;
  margin: 0;
}

</style>