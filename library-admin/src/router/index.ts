import { createRouter, createWebHistory, RouteRecordRaw } from 'vue-router';
import { useAuthStore } from '@/stores/auth';
import LoginView from '@/views/LoginView.vue';
import MainLayout from '@/layouts/MainLayout.vue';
import DashboardView from '@/views/DashboardView.vue';
import BookManageView from '@/views/BookManageView.vue';
import UserManageView from '@/views/UserManageView.vue';
import BorrowManageView from '@/views/BorrowManageView.vue';
import ReservationManageView from '@/views/ReservationManageView.vue';
import SystemSettingView from '@/views/SystemSettingView.vue';

const routes: RouteRecordRaw[] = [
  {
    path: '/login',
    name: 'Login',
    component: LoginView
  },
  {
    path: '/',
    component: MainLayout,
    children: [
      {
        path: '',
        name: 'Dashboard',
        component: DashboardView,
        meta: { requiresAuth: true }
      },
      {
        path: 'books',
        name: 'Books',
        component: BookManageView,
        meta: { requiresAuth: true }
      },
      {
        path: 'users',
        name: 'Users',
        component: UserManageView,
        meta: { requiresAuth: true }
      },
      {
        path: 'borrows',
        name: 'Borrows',
        component: BorrowManageView,
        meta: { requiresAuth: true }
      },
      {
        path: 'reservations',
        name: 'Reservations',
        component: ReservationManageView,
        meta: { requiresAuth: true }
      },
      {
        path: 'settings',
        name: 'Settings',
        component: SystemSettingView,
        meta: { requiresAuth: true }
      }
    ]
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

router.beforeEach((to, from, next) => {
  const authStore = useAuthStore();
  if (to.meta.requiresAuth && !authStore.token) {
    next({ path: '/login', query: { redirect: to.fullPath } });
  } else {
    next();
  }
});

router.onError((error) => {
  const message = String(error?.message || '');
  if (message.includes('Failed to fetch dynamically imported module')) {
    window.location.reload();
  }
});

export default router;

