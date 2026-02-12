import http from './http';

export interface AuthResponse {
  token: string;
  username: string;
  role: string;
}

export const loginApi = async (data: { username: string; password: string }) => {
  const res = await http.post<AuthResponse>('/api/auth/login', data);
  return res.data;
};

