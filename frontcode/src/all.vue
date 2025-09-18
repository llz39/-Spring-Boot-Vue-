<script lang="ts" setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import useButtons from '@/composables/useButtons'
import { ArrowDown } from '@element-plus/icons-vue'

const router = useRouter()

const pushToAll = () => {
    router.push(
        {
            name: 'all'
        }
    )
}

const pushTodenglu = () => {
    router.push(
        {
            name: 'denglu'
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

const input = ref('')

const { buttons } = useButtons()


</script>


<template>
    <el-row>
        <el-col :span="3"></el-col>

        <el-button style="border-color: white;height: 98px;width: 286px;" @click="pushToshouye">
            <img src="/起点.png" alt="起点中文网">
        </el-button>

        <el-col :span="3"></el-col>
        <el-row type="flex" justify="center" align="middle">
            <el-input v-model="input" style="width: 240px" placeholder="Please input" autosize type="textarea" />

            <el-button type="primary">
                <img src="/搜索.png" alt="搜索">
            </el-button>
        </el-row>

        <el-col :span="3"></el-col>
        <div class="head">
            <el-button type="flex" justify="center" align="middle" @click="pushTodenglu">
                <img src="/书.png" alt="书架">
                <span>我的书架</span>
            </el-button>
        </div>
        <el-col :span="3"></el-col>
    </el-row><!-- 第一行 -->
    <el-row>
        <el-col :span="3"></el-col>
        <div class="bookfenlei">
            <div class="categorydropdown">
                <el-dropdown placement="bottom-start">
                    <el-button style="background-color: black;font-size: 25px;color: white;border: none;">
                        <img src="/分类.png" alt="分类">
                        <span style="color: white;font-size: 25px;padding-right: 30px;  ">作品分类</span>
                        <el-icon class="el-icon--right"><arrow-down /></el-icon>
                    </el-button>
                    <template #dropdown>
                        <el-dropdown-menu class="two-column-menu">
                            <div class="menu-column1">
                                <el-dropdown-item><img src="/玄幻.png" alt="玄幻"><span>玄幻</span></el-dropdown-item>
                                <el-dropdown-item><img src="/武侠.png" alt="武侠"><span>武侠</span></el-dropdown-item>
                                <el-dropdown-item><img src="/军事.png" alt="军事"><span>军事</span></el-dropdown-item>
                                <el-dropdown-item><img src="/都市.png" alt="都市"><span>都市</span></el-dropdown-item>
                                <el-dropdown-item><img src="/游戏.png" alt="游戏"><span>游戏</span></el-dropdown-item>
                                <el-dropdown-item><img src="/科幻.png" alt="科幻"><span>科幻</span></el-dropdown-item>
                                <el-dropdown-item><img src="/悬疑.png" alt="悬疑"><span>悬疑</span></el-dropdown-item>
                            </div>
                            <div class="menu-column2">
                                <el-dropdown-item><img src="/奇幻.png" alt="奇幻"><span>奇幻</span></el-dropdown-item>
                                <el-dropdown-item><img src="/仙侠.png" alt="仙侠"><span>仙侠</span></el-dropdown-item>
                                <el-dropdown-item><img src="/现实.png" alt="现实"><span>现实</span></el-dropdown-item>
                                <el-dropdown-item><img src="/历史.png" alt="历史"><span>历史</span></el-dropdown-item>
                                <el-dropdown-item><img src="/体育.png" alt="体育"><span>体育</span></el-dropdown-item>
                                <el-dropdown-item><img src="/诸天无限.png" alt="诸天无限"><span>诸天无限</span></el-dropdown-item>
                                <el-dropdown-item><img src="/轻小说.png" alt="轻小说"><span>轻小说</span></el-dropdown-item>
                            </div>
                        </el-dropdown-menu>
                    </template>
                </el-dropdown>
            </div>
            <el-row v-for="(btn, index) in buttons" :key="btn.id">
                <button @click="btn.clickHandler" class="fenlei">
                    <span class="button-text">{{ btn.text }}</span>
                </button>
            </el-row>
        </div>

    </el-row> <!-- 第二行 -->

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
    align-items: stretch;
    /* 关键点1：使子项拉伸到容器高度 */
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
    display: flex;
    height: 100%;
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

.two-column-menu {
    display: grid;
    grid-template-columns: 1fr 1fr;
    height: 330px;
    background-color: #F7F6F2;
}

.two-column-menu :hover {
    background-color: #F7F6F2;
}

.menu-column1 {
    display: flex;
    flex-direction: column;
    width: 105px;
    height: 50px;
    gap: 5px;
    font-size: 10px;
}

.menu-column2 {
    display: flex;
    flex-direction: column;
    width: 95px;
    height: 50px;
    gap: 5px;
    font-size: 10px;
}
</style>