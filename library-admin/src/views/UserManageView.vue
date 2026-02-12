<template>
  <el-card class="surface-panel">
    <template #header>用户管理</template>
    <el-table :data="users" stripe v-loading="loading">
      <el-table-column prop="username" label="用户名" min-width="140" />
      <el-table-column prop="fullName" label="姓名" min-width="120" />
      <el-table-column prop="email" label="邮箱" min-width="160" />
      <el-table-column prop="role" label="角色" width="100" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button
            v-if="row.status !== 'ACTIVE'"
            size="small"
            type="primary"
            text
            @click="changeStatus(row, 'ACTIVE')"
          >
            启用
          </el-button>
          <el-button
            v-if="row.status !== 'DISABLED'"
            size="small"
            type="danger"
            text
            @click="changeStatus(row, 'DISABLED')"
          >
            禁用
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { ElMessage } from 'element-plus';
import { fetchUsers, updateUserStatus, User } from '@/api/user';

const users = ref<User[]>([]);
const loading = ref(false);

const loadData = async () => {
  loading.value = true;
  try {
    users.value = await fetchUsers();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '加载失败');
  } finally {
    loading.value = false;
  }
};

const changeStatus = async (row: User, status: string) => {
  try {
    await updateUserStatus(row.id, status);
    ElMessage.success('更新成功');
    await loadData();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '更新失败');
  }
};

onMounted(loadData);
</script>

