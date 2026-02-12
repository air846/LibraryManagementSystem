<template>
  <el-card class="surface-panel">
    <template #header>
      <div class="header">
        <span>图书管理</span>
        <el-button type="primary" @click="openCreate">新增图书</el-button>
      </div>
    </template>
    <el-table :data="books" stripe v-loading="loading">
      <el-table-column prop="title" label="书名" min-width="160" />
      <el-table-column prop="author" label="作者" min-width="120" />
      <el-table-column prop="isbn" label="ISBN" width="140" />
      <el-table-column prop="categoryName" label="分类" width="100" />
      <el-table-column label="可借/总量" width="120">
        <template #default="{ row }">
          {{ row.availableCopies }}/{{ row.totalCopies }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" text type="primary" @click="openEdit(row)">编辑</el-button>
          <el-button size="small" text type="danger" @click="remove(row)">删除</el-button>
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

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑图书' : '新增图书'" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="书名">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="作者">
          <el-input v-model="form.author" />
        </el-form-item>
        <el-form-item label="ISBN">
          <el-input v-model="form.isbn" />
        </el-form-item>
        <el-form-item label="分类ID">
          <el-input v-model.number="form.categoryId" />
        </el-form-item>
        <el-form-item label="总量">
          <el-input-number v-model="form.totalCopies" :min="1" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { fetchBooks, createBook, updateBook, deleteBook, Book } from '@/api/book';

const books = ref<Book[]>([]);
const loading = ref(false);
const page = ref(1);
const pageSize = ref(10);
const total = ref(0);

const dialogVisible = ref(false);
const form = reactive<Partial<Book> & { categoryId?: number; totalCopies?: number }>({});

const loadData = async () => {
  loading.value = true;
  try {
    const res = await fetchBooks({ page: page.value - 1, size: pageSize.value });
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
  loadData();
};

const openCreate = () => {
  Object.assign(form, { id: undefined, title: '', author: '', isbn: '', categoryId: 1, totalCopies: 1 });
  dialogVisible.value = true;
};

const openEdit = (row: Book) => {
  Object.assign(form, row);
  dialogVisible.value = true;
};

const save = async () => {
  try {
    if (!form.title || !form.categoryId || !form.totalCopies) {
      ElMessage.warning('请填写必填项');
      return;
    }
    if (form.id) {
      await updateBook(form.id as number, form as any);
      ElMessage.success('更新成功');
    } else {
      await createBook(form as any);
      ElMessage.success('创建成功');
    }
    dialogVisible.value = false;
    await loadData();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '保存失败');
  }
};

const remove = async (row: Book) => {
  try {
    await ElMessageBox.confirm(`确定删除「${row.title}」吗？`, '提示', { type: 'warning' });
    await deleteBook(row.id);
    ElMessage.success('删除成功');
    await loadData();
  } catch {
    // cancel
  }
};

onMounted(loadData);
</script>

<style scoped>
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.pagination {
  margin-top: 16px;
  text-align: right;
}
</style>

