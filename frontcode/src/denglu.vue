<script lang="ts" setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'

const router = useRouter()

const request=reactive({
    id:'',
    username:'',
    password:''
})

const pushToshouye = () => {
    router.push({ name: 'shouye' })
}

const pushToRegister = () => {
    router.push({ name: 'register' })
}

const handleLogin = async ( ) => {
    if (!request.username || !request.password) {
        ElMessage.error('请输入用户名和密码')
        return
    }
    
    try {
        const response = await axios.post('/api/user/login',request)
        if (response.data.code === 200) {
            ElMessage.success('登录成功')
            localStorage.setItem('user', JSON.stringify(response.data.data))
            console.log(response.data.data)
            pushToshouye()
        } else {
            ElMessage.error(response.data.message || '登录失败')
        }
    } catch (error) {
        ElMessage.error('登录请求失败')
        console.error(error)
    }
}

// 添加注册按钮点击事件
const handleRegisterClick = () => {
    pushToRegister()
}
</script>

<template>
    <el-row>
        <el-col :span="3"></el-col>
        <el-button style="border-color: white;height: 98px;width: 286px;" @click="pushToshouye">
            <img src="/起点.png" alt="起点中文网">
        </el-button>
    </el-row>
    <el-row style="width: 100%;height: 3px;background-color: #E1E1E1;"></el-row>
    <el-row style="width: 100%;">
        <el-col :span="5"></el-col>
        <div>
            <img src="/denglu.png" alt="登录" style="margin-top: 100px;margin-right: 50px;">
        </div>
        <div style="margin-top: 120px;margin-left: 50px ;">
            <el-card style="width: 280px;height: 320px;">
                <template #header>
                    <div class="card-header">
                        <span>账号登录</span>
                    </div>
                </template>
                <el-input v-model="request.username" style="width: 240px;height: 35px;;margin-bottom: 10px;margin-top: 15px;"
                    placeholder="请输入账号">
                    <template #prefix>
                        <img src="/账户.png" alt="账户图标" style="width: 20px; height: 20px">
                    </template>
                </el-input>
                <el-input v-model="request.password" style="width: 240px;height: 35px;" type="password" placeholder="请输入密码"
                    show-password>
                    <template #prefix>
                        <img src="/密码锁.png" alt="密码锁" style="width: 20px; height: 20px;font-size: 15px;">
                    </template>
                </el-input>
                <el-row style="margin-top: 10px; margin-bottom: 10px;">
                    <el-button 
                        link 
                        style="height: 25px; color: #999;"
                        @click="handleRegisterClick"
                    >
                        没有账号？立即注册
                    </el-button>
                </el-row>
                <el-button 
                    style="width: 240px;height: 30px;background-color: #E54054;color: white;"
                    @click="handleLogin"
                >
                    登录
                </el-button>
            </el-card>
        </div>
    </el-row>
</template>

<style scoped>

.el-button--link {
  padding: 0;
  height: auto;
}

.el-button--link:hover {
  color: #E54054 !important;
}

.card-header {
  text-align: center;
  font-weight: bold;
}
</style>