<template>
  <el-container class="app-container">
    <el-header class="app-header">
      <div class="logo" @click="goHome">
        <span class="logo-mark">BOOK</span>
        <div>
          <div class="logo-title">Library Store</div>
          <div class="logo-subtitle">米棕极简 · 品质借阅</div>
        </div>
      </div>
      <el-menu
        mode="horizontal"
        :default-active="activePath"
        background-color="transparent"
        text-color="#6f533a"
        active-text-color="#2f2116"
        class="app-menu"
      >
        <el-menu-item index="/" @click="go('/')">首页</el-menu-item>
        <el-menu-item index="/books" @click="go('/books')">图书列表</el-menu-item>
        <el-menu-item v-if="!isLogin" index="/login" @click="go('/login')">登录</el-menu-item>
        <el-menu-item v-if="!isLogin" index="/register" @click="go('/register')">注册</el-menu-item>
        <el-sub-menu v-else index="/profile" class="profile-sub-menu">
          <template #title>
            <span class="profile-title">{{ userStore.username || '个人中心' }}</span>
          </template>
          <el-menu-item class="profile-menu-item" index="/profile" @click="go('/profile')">我的借阅/预约</el-menu-item>
          <el-menu-item class="logout-menu-item" index="logout" @click="logout">退出登录</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-header>
    <el-main class="app-main">
      <div class="page-shell">
        <router-view />
      </div>
    </el-main>
  </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useUserStore } from './stores/user';

const router = useRouter();
const route = useRoute();
const userStore = useUserStore();

const activePath = computed(() => route.path);
const isLogin = computed(() => !!userStore.token);

const go = (path: string) => {
  if (route.path !== path) {
    router.push(path);
  }
};

const goHome = () => {
  router.push('/');
};

const logout = () => {
  userStore.logout();
  router.push('/login');
};
</script>

<style scoped>
.app-container {
  min-height: 100vh;
}

.app-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 86px;
  padding: 0 28px;
  background: rgba(255, 251, 245, 0.88);
  backdrop-filter: blur(10px);
  border-bottom: 1px solid #e8d7c6;
}

.logo {
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
}

.logo-mark {
  padding: 8px 11px;
  font-size: 12px;
  letter-spacing: 0.16em;
  color: #fffaf4;
  border-radius: 999px;
  background: linear-gradient(125deg, #8b6a4f, #684a32);
}

.logo-title {
  font-size: 20px;
  font-weight: 600;
  color: #3d2e22;
}

.logo-subtitle {
  font-size: 12px;
  color: #8a735d;
}

.app-menu {
  border-bottom: none;
}

.app-main {
  padding: 30px 22px;
}

:deep(.logout-menu-item) {
  color: #ff4d4f !important;
  font-weight: 600;
}

:deep(.logout-menu-item:hover),
:deep(.logout-menu-item.is-active) {
  color: #fff !important;
  background-color: #ff4d4f !important;
}

:deep(.profile-sub-menu .el-sub-menu__title) {
  color: #7a6653 !important;
  border-radius: 999px;
}

:deep(.profile-sub-menu .el-sub-menu__title:hover),
:deep(.profile-sub-menu.is-opened .el-sub-menu__title) {
  color: #3d2e22 !important;
  background-color: #f3e5d7 !important;
}

:deep(.profile-menu-item) {
  color: #7a4a1d !important;
  font-weight: 600;
}

:deep(.profile-menu-item:hover),
:deep(.profile-menu-item.is-active) {
  color: #fff !important;
  background-color: #8b6a4f !important;
}

:deep(.el-menu--horizontal > .el-menu-item) {
  margin-right: 8px;
  border-radius: 999px;
  color: #745f4d !important;
}

:deep(.el-menu--horizontal > .el-menu-item.is-active),
:deep(.el-menu--horizontal > .el-menu-item:hover) {
  color: #2f2116 !important;
  background-color: #f2dfcc !important;
}
</style>

