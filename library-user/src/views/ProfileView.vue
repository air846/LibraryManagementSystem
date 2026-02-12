<template>
  <div class="profile">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="surface-card">
          <h3>个人信息</h3>
          <p><strong>用户名：</strong>{{ profile?.username }}</p>
          <p><strong>姓名：</strong>{{ profile?.fullName || '-' }}</p>
          <p><strong>邮箱：</strong>{{ profile?.email || '-' }}</p>
          <div style="margin-top: 16px; text-align: center">
            <el-button class="logout-button" type="danger" size="small" @click="handleLogout">退出登录</el-button>
          </div>
        </el-card>
      </el-col>
      <el-col :span="18">
        <el-card class="surface-card">
          <el-tabs v-model="activeTab">
            <el-tab-pane label="借阅记录" name="borrow">
              <el-table :data="borrows" stripe v-loading="loadingBorrow">
                <el-table-column prop="bookTitle" label="书名" min-width="160" />
                <el-table-column prop="borrowDate" label="借阅时间" width="180" />
                <el-table-column prop="dueDate" label="到期时间" width="180" />
                <el-table-column prop="status" label="状态" width="100" />
                <el-table-column label="操作" width="200">
                  <template #default="{ row }">
                    <el-button
                      v-if="row.status === 'BORROWED' || row.status === 'OVERDUE'"
                      size="small"
                      type="primary"
                      text
                      @click="returnBook(row.id)"
                    >
                      归还
                    </el-button>
                    <el-button
                      v-if="row.status === 'BORROWED' || row.status === 'OVERDUE'"
                      size="small"
                      type="success"
                      text
                      @click="renewBook(row.id)"
                    >
                      续借
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-tab-pane>
            <el-tab-pane label="预约记录" name="reservation">
              <el-table :data="reservations" stripe v-loading="loadingReservation">
                <el-table-column prop="bookTitle" label="书名" min-width="160" />
                <el-table-column prop="reservationDate" label="预约时间" width="180" />
                <el-table-column prop="status" label="状态" width="100" />
                <el-table-column label="操作" width="120">
                  <template #default="{ row }">
                    <el-button
                      v-if="row.status === 'PENDING'"
                      size="small"
                      type="danger"
                      text
                      @click="cancelReservation(row.id)"
                    >
                      取消
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-tab-pane>
          </el-tabs>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { useUserStore } from '@/stores/user';
import { listMyBorrowsApi, BorrowRecord, returnBookApi, renewBookApi } from '@/api/borrow';
import { listMyReservationsApi, ReservationRecord, cancelReservationApi } from '@/api/reservation';

const userStore = useUserStore();
const router = useRouter();

const profile = ref<any>(null);
const activeTab = ref('borrow');
const borrows = ref<BorrowRecord[]>([]);
const reservations = ref<ReservationRecord[]>([]);
const loadingBorrow = ref(false);
const loadingReservation = ref(false);

const loadProfile = async () => {
  try {
    profile.value = await userStore.fetchProfile();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '加载个人信息失败');
  }
};

const loadBorrows = async () => {
  loadingBorrow.value = true;
  try {
    borrows.value = await listMyBorrowsApi();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '加载借阅记录失败');
  } finally {
    loadingBorrow.value = false;
  }
};

const loadReservations = async () => {
  loadingReservation.value = true;
  try {
    reservations.value = await listMyReservationsApi();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '加载预约记录失败');
  } finally {
    loadingReservation.value = false;
  }
};

const returnBook = async (id: number) => {
  try {
    await returnBookApi(id);
    ElMessage.success('归还成功');
    await loadBorrows();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '归还失败');
  }
};

const renewBook = async (id: number) => {
  try {
    await renewBookApi(id);
    ElMessage.success('续借成功');
    await loadBorrows();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '续借失败');
  }
};

const cancelReservation = async (id: number) => {
  try {
    await cancelReservationApi(id);
    ElMessage.success('取消预约成功');
    await loadReservations();
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '取消失败');
  }
};

const handleLogout = () => {
  userStore.logout();
  router.replace('/login');
};

onMounted(async () => {
  await loadProfile();
  await loadBorrows();
  await loadReservations();
});
</script>

<style scoped>
.profile {
  max-width: 1100px;
  margin: 0 auto;
}

.logout-button {
  font-weight: 600;
}
</style>

