<template>
  <div class="login-wrapper">
    <el-card class="login-card surface-panel">
      <div class="banner">
        <img
          src="https://images.unsplash.com/photo-1521587760476-6c12a4b040da?auto=format&fit=crop&w=1200&q=80"
          alt="books close-up"
        />
      </div>
      <div class="content">
        <h2 class="title">管理员登录</h2>
        <p class="subtitle">极简管理后台 · 安全访问</p>
        <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
          <el-form-item label="用户名" prop="username">
            <el-input v-model="form.username" autocomplete="username" />
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="form.password" type="password" autocomplete="current-password" />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :loading="loading" @click="onSubmit">登录</el-button>
          </el-form-item>
        </el-form>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { ElMessage, FormInstance, FormRules } from 'element-plus';
import { useAuthStore } from '@/stores/auth';

const router = useRouter();
const route = useRoute();
const authStore = useAuthStore();

const form = reactive({
  username: 'admin',
  password: 'admin123'
});

const rules: FormRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
};

const formRef = ref<FormInstance>();
const loading = ref(false);

const onSubmit = () => {
  formRef.value?.validate(async (valid) => {
    if (!valid) return;
    loading.value = true;
    try {
      await authStore.login(form);
      ElMessage.success('登录成功');
      const redirect = (route.query.redirect as string) || '/';
      router.replace(redirect);
    } catch (e: any) {
      ElMessage.error(e?.message || e?.response?.data?.message || '登录失败');
    } finally {
      loading.value = false;
    }
  });
};
</script>

<style scoped>
.login-wrapper {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  padding: 20px;
}

.login-card {
  width: 760px;
  display: grid;
  grid-template-columns: 1.15fr 1fr;
  overflow: hidden;
}

.banner img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.content {
  padding: 34px 30px;
}

.title {
  margin: 0;
}

.subtitle {
  margin: 6px 0 20px;
  color: #7b6654;
}
</style>

