<template>
  <div class="home">
    <section class="hero-card">
      <img
        class="hero-image"
        src="https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=1800&q=80"
        alt="books showcase"
      />
      <div class="hero-content">
        <p class="hero-tag">EDITOR'S PICK</p>
        <h2 class="page-heading">极简阅读空间，探索高质图书</h2>
        <p class="page-subtitle">
          采用米色与棕色层次，聚焦图书内容本身，快速检索、借阅与预约都在一个清爽体验内完成。
        </p>
        <div class="hero-actions">
          <el-button size="large" type="primary" @click="$router.push('/books')">浏览图书</el-button>
          <el-button size="large" plain @click="$router.push('/profile')">查看我的记录</el-button>
        </div>
      </div>
    </section>

    <el-row :gutter="20" class="quick-panels">
      <el-col :span="12">
        <el-card class="surface-card">
          <h3>沉浸式检索</h3>
          <p>支持按书名、作者和 ISBN 检索，聚焦结果展示，信息一目了然。</p>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="surface-card">
          <h3>高效借阅流程</h3>
          <p>详情页可直接借阅或预约，个人中心统一管理借阅与预约记录。</p>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
.home {
  display: flex;
  flex-direction: column;
  gap: 22px;
}

.hero-content {
  padding: 24px 26px 28px;
}

.hero-tag {
  margin: 0 0 8px;
  color: #8d6848;
  font-size: 12px;
  letter-spacing: 0.16em;
}

.hero-actions {
  margin-top: 20px;
  display: flex;
  gap: 12px;
}

.quick-panels h3 {
  margin: 0 0 8px;
  font-size: 20px;
}

.quick-panels p {
  margin: 0;
  color: #7a6653;
}
</style>
