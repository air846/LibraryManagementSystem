<template>
  <el-container class="layout">
    <el-aside width="220px" class="aside">
      <div class="logo">
        <span class="logo-mark">ADMIN</span>
        <div>
          <div class="logo-title">Library Console</div>
          <div class="logo-sub">米棕极简管理端</div>
        </div>
      </div>
      <el-menu :default-active="active" router class="menu">
        <el-menu-item index="/">
          <span>仪表盘</span>
        </el-menu-item>
        <el-menu-item index="/books">
          <span>图书管理</span>
        </el-menu-item>
        <el-menu-item index="/users">
          <span>用户管理</span>
        </el-menu-item>
        <el-menu-item index="/borrows">
          <span>借阅管理</span>
        </el-menu-item>
        <el-menu-item index="/reservations">
          <span>预约管理</span>
        </el-menu-item>
        <el-menu-item index="/settings">
          <span>系统设置</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <div>
          <h1 class="header-title">运营总览</h1>
          <p class="header-subtitle">现代极简工作台 · 聚焦图书业务数据</p>
        </div>
        <div class="right">
          <span class="username">{{ authStore.username }}</span>
          <el-button plain @click="handleLogout">退出</el-button>
        </div>
      </el-header>
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useAuthStore } from '@/stores/auth';

const route = useRoute();
const router = useRouter();
const authStore = useAuthStore();

const active = computed(() => route.path || '/');

const handleLogout = () => {
  authStore.logout();
  router.replace('/login');
};
</script>

<style scoped>
.layout {
  min-height: 100vh;
}

.aside {
  background: #f6eadc;
  border-right: 1px solid #dbc8b6;
}

.logo {
  height: 84px;
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 0 18px;
  color: #3d2e24;
}

.logo-mark {
  padding: 6px 10px;
  border-radius: 999px;
  letter-spacing: 0.12em;
  font-size: 12px;
  background: linear-gradient(125deg, #836144, #654a33);
  color: #fff9f1;
}

.logo-title {
  font-size: 18px;
  font-weight: 600;
}

.logo-sub {
  color: #7d6753;
  font-size: 12px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  min-height: 84px;
  padding: 0 24px;
  background: rgba(255, 250, 244, 0.9);
  border-bottom: 1px solid #e4d5c5;
}

.header-title {
  margin: 0;
  font-size: 24px;
  font-weight: 600;
}

.header-subtitle {
  margin: 6px 0 0;
  color: #7b6654;
}

.menu {
  border-right: none;
  background: transparent;
}

:deep(.menu .el-menu-item) {
  margin: 4px 10px;
  border-radius: 12px;
  color: #674f3a;
}

:deep(.menu .el-menu-item.is-active),
:deep(.menu .el-menu-item:hover) {
  background: #e8d3bf;
  color: #2f2117;
}

.right {
  display: flex;
  align-items: center;
  gap: 10px;
}

.username {
  color: #5f4835;
  font-weight: 600;
}

.main {
  padding: 20px;
}
</style>

