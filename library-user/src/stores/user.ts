import { defineStore } from 'pinia';
import { ref } from 'vue';
import { loginApi, registerApi, getProfileApi } from '@/api/user';

export const useUserStore = defineStore('user', () => {
  const token = ref<string | null>(localStorage.getItem('token'));
  const username = ref<string | null>(localStorage.getItem('username'));
  const role = ref<string | null>(localStorage.getItem('role'));

  const setAuth = (t: string, u: string, r: string) => {
    token.value = t;
    username.value = u;
    role.value = r;
    localStorage.setItem('token', t);
    localStorage.setItem('username', u);
    localStorage.setItem('role', r);
  };

  const clearAuth = () => {
    token.value = null;
    username.value = null;
    role.value = null;
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    localStorage.removeItem('role');
  };

  const login = async (form: { username: string; password: string }) => {
    const res = await loginApi(form);
    setAuth(res.token, res.username, res.role);
  };

  const register = async (form: { username: string; password: string; fullName?: string; email?: string }) => {
    const res = await registerApi(form);
    setAuth(res.token, res.username, res.role);
  };

  const fetchProfile = async () => {
    return getProfileApi();
  };

  const logout = () => {
    clearAuth();
  };

  return {
    token,
    username,
    role,
    login,
    register,
    fetchProfile,
    logout
  };
});

