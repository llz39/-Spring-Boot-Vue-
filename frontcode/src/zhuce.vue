<script lang="ts" setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'

const router = useRouter()

const username = ref('')
const password = ref('')
const confirmPassword = ref('')
const nickname = ref('')


const selectRole = ref('')

const options = [
    {
        value: 'USER',
        label: '用户'
    },
    {
        value: 'AUTHOR',
        label: '作者'
    },
    {
        value: 'ADMIN',
        label: '管理员'
    }
]

const pushToshouye = () => {
    router.push({ name: 'shouye' })
}

const handleRegister = async () => {
    console.log('当前选择的角色:', selectRole.value)
    if (!username.value || !password.value) {
        ElMessage.error('请输入用户名和密码')
        return
    }

    if (!selectRole.value) {
        ElMessage.error('请选择角色')
        return
    }

    if (password.value !== confirmPassword.value) {
        ElMessage.error('两次输入的密码不一致')
        return
    }
    try {
        const response = await axios.post('/api/user/register', {
            username: username.value,
            nickname: nickname.value,
            password: password.value,
            role: selectRole.value
        }, {
            withCredentials: true
        })

        if (response.data.code === 200) {
            ElMessage.success('注册成功')
            router.push({ name: 'denglu' }) // 跳转到登录页面
        } else {
            ElMessage.error(response.data.message || '注册失败')
        }
    } catch (error) {
        ElMessage.error('注册请求失败')
        console.error("注册请求失败详情:", error.response?.data || error.message);
        console.error(error)
    }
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
            <img src="/denglu.png" alt="注册" style="margin-top: 100px;margin-right: 50px;">
        </div>
        <div style="margin-top: 120px;margin-left: 50px ;">
            <el-card style="width: 280px;">
                <template #header>
                    <div class="card-header">
                        <span>用户注册</span>
                    </div>
                </template>
                <el-input v-model="username" style="width: 240px;height: 35px;margin-bottom: 10px;margin-top: 15px;"
                    placeholder="请输入账号">
                    <template #prefix>
                        <img src="/账户.png" alt="账户图标" style="width: 20px; height: 20px">
                    </template>
                </el-input>
                <el-input v-model="nickname" style="width: 240px;height: 35px;margin-bottom: 10px;"
                    placeholder="请输入昵称">
                    <template #prefix>
                        <img src="/账户.png" alt="账户图标" style="width: 20px; height: 20px">
                    </template>
                </el-input>
                <el-input v-model="password" style="width: 240px;height: 35px;" type="password" placeholder="请输入密码"
                    show-password>
                    <template #prefix>
                        <img src="/密码锁.png" alt="密码锁" style="width: 20px; height: 20px;">
                    </template>
                </el-input>
                <el-input v-model="confirmPassword" style="width: 240px;height: 35px;margin-top: 10px;" type="password"
                    placeholder="请确认密码" show-password>
                    <template #prefix>
                        <img src="/密码锁.png" alt="密码锁" style="width: 20px; height: 20px;">
                    </template>
                </el-input>
                <el-form-item label="身份类型" style="margin-top: 20px;">
                    <el-select v-model="selectRole" placeholder="请选择" style="width: 100px">
                        <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
                    </el-select>
                </el-form-item>
                <el-button style="width: 240px;height: 30px;background-color: #E54054;color: white;"
                    @click="handleRegister">注册</el-button>
                <el-row style="margin-top: 10px;">
                    <el-button link @click="router.push({ name: 'denglu' })">已有账号？立即登录</el-button>
                </el-row>
            </el-card>
        </div>
    </el-row>
</template>