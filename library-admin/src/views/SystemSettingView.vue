<template>
  <el-card class="surface-panel">
    <template #header>系统设置</template>
    <el-form :model="form" label-width="160px" v-loading="loading">
      <el-form-item label="默认借阅天数 (borrow_days_default)">
        <el-input v-model="form.borrow_days_default" style="width: 220px" />
      </el-form-item>
      <el-form-item label="最大续借次数 (max_renew_times)">
        <el-input v-model="form.max_renew_times" style="width: 220px" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" :loading="saving" @click="save">保存</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue';
import { ElMessage } from 'element-plus';
import { fetchSettings, updateSetting, SystemSetting } from '@/api/setting';

const loading = ref(false);
const saving = ref(false);
const form = reactive<Record<string, string>>({
  borrow_days_default: '',
  max_renew_times: ''
});

const loadData = async () => {
  loading.value = true;
  try {
    const list = await fetchSettings();
    const map: Record<string, SystemSetting> = {};
    list.forEach((s) => {
      map[s.key] = s;
    });
    form.borrow_days_default = map.borrow_days_default?.value || '';
    form.max_renew_times = map.max_renew_times?.value || '';
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '加载失败');
  } finally {
    loading.value = false;
  }
};

const save = async () => {
  saving.value = true;
  try {
    await updateSetting('borrow_days_default', { value: form.borrow_days_default });
    await updateSetting('max_renew_times', { value: form.max_renew_times });
    ElMessage.success('保存成功');
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || e.message || '保存失败');
  } finally {
    saving.value = false;
  }
};

onMounted(loadData);
</script>

