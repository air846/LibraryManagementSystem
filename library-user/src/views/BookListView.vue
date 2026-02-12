<template>
  <div class="book-list">
    <div class="book-list-header">
      <h2 class="page-heading">图书目录</h2>
      <p class="page-subtitle">以极简信息层级展示书籍，快速筛选并进入详情。</p>
    </div>
    <el-card class="surface-card">
      <div class="toolbar">
        <el-input
          v-model="keyword"
          placeholder="输入书名、作者或 ISBN 搜索"
          clearable
          class="search-input"
          @keyup.enter="loadBooks"
        />
        <el-button type="primary" @click="loadBooks">搜索</el-button>
      </div>
      <el-table :data="books" stripe v-loading="loading">
        <el-table-column prop="title" label="书名" min-width="180" />
        <el-table-column prop="author" label="作者" min-width="120" />
        <el-table-column prop="isbn" label="ISBN" width="140" />
        <el-table-column prop="categoryName" label="分类" width="100" />
        <el-table-column label="可借/总量" width="120">
          <template #default="{ row }">
            {{ row.availableCopies }}/{{ row.totalCopies }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="140">
          <template #default="{ row }">
            <el-button size="small" type="primary" text @click="goDetail(row.id)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pagination">
        <el-pagination
          background
          layout="prev, pager, next"
          :page-size="pageSize"
          :current-page="page"
          :total="total"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { fetchBooks, Book } from '@/api/book';

const router = useRouter();

const keyword = ref('');
const books = ref<Book[]>([]);
const loading = ref(false);
const page = ref(1);
const pageSize = ref(10);
const total = ref(0);

const loadBooks = async () => {
  loading.value = true;
  try {
    const res = await fetchBooks({
      keyword: keyword.value,
      page: page.value - 1,
      size: pageSize.value
    });
    books.value = res.content;
    total.value = res.totalElements;
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '加载失败');
  } finally {
    loading.value = false;
  }
};

const handlePageChange = (p: number) => {
  page.value = p;
  loadBooks();
};

const goDetail = (id: number) => {
  router.push(`/books/${id}`);
};

onMounted(loadBooks);
</script>

<style scoped>
.book-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.book-list-header {
  padding: 6px 2px;
}

.toolbar {
  display: flex;
  margin-bottom: 16px;
}

.search-input {
  flex: 1;
  margin-right: 8px;
}

.pagination {
  margin-top: 16px;
  text-align: right;
}
</style>

