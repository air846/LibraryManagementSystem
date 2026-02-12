import http from './http';

export interface User {
  id: number;
  username: string;
  fullName?: string;
  email?: string;
  role: string;
  status: string;
}

export const fetchUsers = async () => {
  const res = await http.get<User[]>('/api/users');
  return res.data;
};

export const updateUserStatus = async (id: number, status: string) => {
  const res = await http.put<User>(`/api/users/${id}/status`, null, { params: { status } });
  return res.data;
};

