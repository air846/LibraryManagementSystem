<template>
  <el-card class="surface-panel">
    <template #header>借阅管理</template>
    <el-table :data="records" stripe v-loading="loading">
      <el-table-column prop="bookTitle" label="书名" min-width="160" />
      <el-table-column prop="borrowDate" label="借阅时间" width="180" />
      <el-table-column prop="dueDate" label="到期时间" width="180" />
      <el-table-column prop="returnDate" label="归还时间" width="180" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column prop="renewCount" label="续借次数" width="100" />
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { ElMessage } from 'element-plus';
import { fetchBorrowRecords, BorrowRecord } from '@/api/borrow';

const records = ref<BorrowRecord[]>([]);
const loading = ref(false);

const loadData = async () => {
  loading.value = true;
  try {
    records.value = await fetchBorrowRecords();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '加载失败');
  } finally {
    loading.value = false;
  }
};

onMounted(loadData);
</script>

