import http from './http';

export interface SystemSetting {
  id: number;
  key: string;
  value: string;
  description?: string;
}

export const fetchSettings = async () => {
  const res = await http.get<SystemSetting[]>('/api/settings');
  return res.data;
};

export const updateSetting = async (key: string, data: { value: string; description?: string }) => {
  const res = await http.put<SystemSetting>(`/api/settings/${key}`, data);
  return res.data;
};

