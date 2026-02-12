import http from './http';

export interface LoginRequest {
  username: string;
  password: string;
}

export interface RegisterRequest extends LoginRequest {
  fullName?: string;
  email?: string;
}

export interface AuthResponse {
  token: string;
  username: string;
  role: string;
}

export const loginApi = async (data: LoginRequest): Promise<AuthResponse> => {
  const res = await http.post<AuthResponse>('/api/auth/login', data);
  return res.data;
};

export const registerApi = async (data: RegisterRequest): Promise<AuthResponse> => {
  const res = await http.post<AuthResponse>('/api/auth/register', data);
  return res.data;
};

export const getProfileApi = async () => {
  const res = await http.get('/api/auth/me');
  return res.data;
};

