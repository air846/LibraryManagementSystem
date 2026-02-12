<template>
  <div class="dashboard">
    <section class="display-hero">
      <img
        src="https://images.unsplash.com/photo-1516979187457-637abb4f9353?auto=format&fit=crop&w=1800&q=80"
        alt="book close-up"
      />
      <div class="hero-content">
        <h2 class="page-title">时尚化图书运营看板</h2>
        <p class="page-desc">高清特写视觉 + 极简数据模块，帮助管理员快速定位运营状态与风险。</p>
      </div>
    </section>

    <el-row :gutter="18">
      <el-col :span="6">
        <el-card class="surface-panel stat-card">
          <div class="stat-title">图书总数</div>
          <div class="stat-value">{{ stats.totalBooks }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="surface-panel stat-card">
          <div class="stat-title">用户总数</div>
          <div class="stat-value">{{ stats.totalUsers }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="surface-panel stat-card">
          <div class="stat-title">借阅记录</div>
          <div class="stat-value">{{ stats.totalBorrows }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="surface-panel stat-card">
          <div class="stat-title">预约记录</div>
          <div class="stat-value">{{ stats.totalReservations }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="18" class="chart-row">
      <el-col :span="12">
        <el-card class="surface-panel">
          <template #header>借阅状态分布</template>
          <v-chart class="chart" :option="borrowOptions" autoresize />
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="surface-panel">
          <template #header>预约状态分布</template>
          <v-chart class="chart" :option="reservationOptions" autoresize />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue';
import type { EChartsOption } from 'echarts';
import { fetchBooks } from '@/api/book';
import { fetchUsers } from '@/api/user';
import { fetchBorrowRecords } from '@/api/borrow';
import { fetchReservations } from '@/api/reservation';

const stats = reactive({
  totalBooks: 0,
  totalUsers: 0,
  totalBorrows: 0,
  totalReservations: 0
});

const borrowOptions = ref<EChartsOption>({
  tooltip: { trigger: 'item' },
  legend: { top: 'bottom' },
  color: ['#8b6a4f', '#bf8650', '#d9a269', '#d0814f', '#7f5b3f'],
  series: [
    {
      type: 'pie',
      radius: '70%',
      data: []
    }
  ]
});

const reservationOptions = ref<EChartsOption>({
  tooltip: { trigger: 'item' },
  legend: { top: 'bottom' },
  color: ['#bf8650', '#d9a269', '#c27542', '#7f5b3f', '#8b6a4f'],
  series: [
    {
      type: 'pie',
      radius: '70%',
      data: []
    }
  ]
});

const loadStats = async () => {
  const [bookPage, users, borrows, reservations] = await Promise.all([
    fetchBooks({ page: 0, size: 1 }),
    fetchUsers(),
    fetchBorrowRecords(),
    fetchReservations()
  ]);
  stats.totalBooks = bookPage.totalElements;
  stats.totalUsers = users.length;
  stats.totalBorrows = borrows.length;
  stats.totalReservations = reservations.length;

  const borrowStatusCount: Record<string, number> = {};
  borrows.forEach((b) => {
    borrowStatusCount[b.status] = (borrowStatusCount[b.status] || 0) + 1;
  });
  const reservationStatusCount: Record<string, number> = {};
  reservations.forEach((r) => {
    reservationStatusCount[r.status] = (reservationStatusCount[r.status] || 0) + 1;
  });

  borrowOptions.value = {
    ...borrowOptions.value,
    series: [
      {
        type: 'pie',
        radius: '70%',
        data: Object.keys(borrowStatusCount).map((k) => ({ name: k, value: borrowStatusCount[k] }))
      }
    ]
  };

  reservationOptions.value = {
    ...reservationOptions.value,
    series: [
      {
        type: 'pie',
        radius: '70%',
        data: Object.keys(reservationStatusCount).map((k) => ({ name: k, value: reservationStatusCount[k] }))
      }
    ]
  };
};

onMounted(() => {
  loadStats();
});
</script>

<style scoped>
.dashboard {
  display: flex;
  flex-direction: column;
  gap: 18px;
}

.hero-content {
  padding: 18px 24px 24px;
}

.stat-card {
  min-height: 128px;
}

.chart-row {
  margin-top: 2px;
}

.chart {
  width: 100%;
  height: 260px;
}

.stat-title {
  font-size: 14px;
  color: #7b6654;
}

.stat-value {
  margin-top: 10px;
  font-size: 30px;
  font-weight: 600;
  color: #3d2e24;
}
</style>
