<script lang="ts" setup>
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Plus } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const user = ref(JSON.parse(localStorage.getItem('user')))

const form = ref({
    id: user.value.id,
    nickname: user.value.nickname,
    email: user.value.email,
    password: '',
    avatar: user.value.avatar
})
console.log(form.value)


const uploadAvatarUrl = '/api/user/uploadAvatar'
const headers = { Authorization: `Bearer ${localStorage.getItem('token')}` }

const handleAvatarSuccess = (response: any) => {
    if (response.code === 200) {
        form.value.avatar = response.data // 更新头像URL
        ElMessage.success('头像上传成功')
    } else {
        ElMessage.error(response.msg)
    }
}

const beforeAvatarUpload = (file: File) => {
    const isImage = file.type.startsWith('image/')
    const isLt2M = file.size / 1024 / 1024 < 20
    if (!isImage) {
        ElMessage.error('请上传图片文件')
    }
    if (!isLt2M) {
        ElMessage.error('图片大小不能超过2MB')
    }
    return isImage && isLt2M
}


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
        image: '/消息.png',
        text: '消息中心',
        routename: 'setting'
    }
])

const handleInformationClick = (routename: string) => {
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

const submitForm = async () => {
    try {
        const response = await axios.patch('/api/user/update', form.value)
        if (response.data.code === 200) {
            const updatedUser = response.data.data
            localStorage.setItem('user', JSON.stringify(updatedUser))
            user.value = updatedUser
            form.value.password = '' // 清空密码字段
            ElMessage.success('修改成功')
            router.push({ name: 'my' })
        } else {
            ElMessage.error(response.data.msg)
        }
    } catch (error) {
        ElMessage.error('修改失败，请稍后重试')
    }
}


</script>

<template>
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
                        {{ user.nickname }}</el-button>
                    <template #dropdown>
                        <el-dropdown-item><span>充值</span></el-dropdown-item>
                        <el-dropdown-item @click="pushToSetting"><span>个人设置</span></el-dropdown-item>
                        <el-dropdown-item @click="logout"><span>退出登录</span></el-dropdown-item>
                    </template>
                </el-dropdown>
            </el-row>
        </el-row>
    </div>
    <div style="width: 70%;margin-left: 15%;">
        <el-form :model="form" label-width="100px" style="margin: 20px;">
            <el-form-item label="昵称">
                <el-input v-model="form.nickname" />
            </el-form-item>
            <el-form-item label="邮箱">
                <el-input v-model="form.email" />
            </el-form-item>
            <el-form-item label="新密码">
                <el-input type="password" v-model="form.password" placeholder="留空则不修改密码" />
            </el-form-item>
            <el-form-item label="头像">
                <el-upload class="avatar-uploader" :action="uploadAvatarUrl" :show-file-list="false"
                    :on-success="handleAvatarSuccess" :before-upload="beforeAvatarUpload" :headers="headers">
                    <img v-if="form.avatar" :src="form.avatar" class="avatar" />
                    <el-icon v-else class="avatar-uploader-icon">
                        <Plus />
                    </el-icon>
                </el-upload>
            </el-form-item>
            <el-form-item>
                <el-button type="primary" @click="submitForm">保存修改</el-button>
            </el-form-item>
        </el-form>
    </div>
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

.avatar-uploader .avatar {
    width: 100px;
    height: 100px;
    display: block;
}

.avatar-uploader .el-upload {
    border: 1px dashed var(--el-border-color);
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
    border-color: var(--el-color-primary);
}

.avatar-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 100px;
    height: 100px;
    text-align: center;
}
</style>