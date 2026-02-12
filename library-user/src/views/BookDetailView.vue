<template>
  <div class="book-detail">
    <el-card class="surface-card" v-loading="loading">
      <template #header>
        <div class="header">
          <span>{{ book?.title || '图书详情' }}</span>
          <el-space>
            <el-button type="primary" :disabled="!canBorrow" @click="borrowBook">借阅</el-button>
            <el-button type="success" :disabled="!canReserve" @click="reserveBook">预约</el-button>
          </el-space>
        </div>
      </template>
      <div v-if="book">
        <el-row :gutter="20">
          <el-col :span="16">
            <p><strong>作者：</strong>{{ book.author || '-' }}</p>
            <p><strong>ISBN：</strong>{{ book.isbn || '-' }}</p>
            <p><strong>分类：</strong>{{ book.categoryName || '-' }}</p>
            <p><strong>库存：</strong>{{ book.availableCopies }}/{{ book.totalCopies }}</p>
            <p><strong>简介：</strong></p>
            <p>{{ book.description || '暂无简介' }}</p>
          </el-col>
        </el-row>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { ElMessage, ElMessageBox } from 'element-plus';
import { fetchBookDetail, Book } from '@/api/book';
import { borrowBookApi } from '@/api/borrow';
import { createReservationApi } from '@/api/reservation';
import { useUserStore } from '@/stores/user';

const route = useRoute();
const router = useRouter();
const userStore = useUserStore();

const book = ref<Book | null>(null);
const loading = ref(false);

const canBorrow = computed(() => (book.value?.availableCopies || 0) > 0);
const canReserve = computed(() => !!book.value);

const loadDetail = async () => {
  const id = Number(route.params.id);
  if (!id) return;
  loading.value = true;
  try {
    const res = await fetchBookDetail(id);
    book.value = res;
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '加载失败');
  } finally {
    loading.value = false;
  }
};

const ensureLogin = async () => {
  if (!userStore.token) {
    await ElMessageBox.confirm('该操作需要登录，是否跳转到登录页？', '提示', {
      type: 'warning'
    });
    router.push({ path: '/login', query: { redirect: route.fullPath } });
    return false;
  }
  return true;
};

const borrowBook = async () => {
  if (!(await ensureLogin())) return;
  if (!book.value) return;
  try {
    await borrowBookApi(book.value.id);
    ElMessage.success('借阅成功');
    await loadDetail();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '借阅失败');
  }
};

const reserveBook = async () => {
  if (!(await ensureLogin())) return;
  if (!book.value) return;
  try {
    await createReservationApi(book.value.id);
    ElMessage.success('预约成功');
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '预约失败');
  }
};

onMounted(loadDetail);
</script>

<style scoped>
.book-detail {
  max-width: 900px;
  margin: 0 auto;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>

