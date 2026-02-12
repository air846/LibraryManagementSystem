import { defineStore } from 'pinia';
import { ref } from 'vue';
import { loginApi, AuthResponse } from '@/api/auth';

export const useAuthStore = defineStore('auth', () => {
  const token = ref<string | null>(localStorage.getItem('admin_token'));
  const username = ref<string | null>(localStorage.getItem('admin_username'));
  const role = ref<string | null>(localStorage.getItem('admin_role'));

  const setAuth = (res: AuthResponse) => {
    token.value = res.token;
    username.value = res.username;
    role.value = res.role;
    localStorage.setItem('admin_token', res.token);
    localStorage.setItem('admin_username', res.username);
    localStorage.setItem('admin_role', res.role);
  };

  const clearAuth = () => {
    token.value = null;
    username.value = null;
    role.value = null;
    localStorage.removeItem('admin_token');
    localStorage.removeItem('admin_username');
    localStorage.removeItem('admin_role');
  };

  const login = async (data: { username: string; password: string }) => {
    const res = await loginApi(data);
    if (res.role !== 'ADMIN') {
      throw new Error('仅管理员可以登录管理端');
    }
    setAuth(res);
  };

  const logout = () => {
    clearAuth();
  };

  return {
    token,
    username,
    role,
    login,
    logout
  };
});

