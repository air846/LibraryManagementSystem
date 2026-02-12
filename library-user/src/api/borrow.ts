import http from './http';

export interface BorrowRecord {
  id: number;
  bookId: number;
  bookTitle: string;
  borrowDate: string;
  dueDate: string;
  returnDate?: string;
  status: string;
  renewCount: number;
}

export const borrowBookApi = async (bookId: number) => {
  const res = await http.post<BorrowRecord>('/api/borrows', { bookId });
  return res.data;
};

export const returnBookApi = async (id: number) => {
  const res = await http.post<BorrowRecord>(`/api/borrows/${id}/return`);
  return res.data;
};

export const renewBookApi = async (id: number) => {
  const res = await http.post<BorrowRecord>(`/api/borrows/${id}/renew`);
  return res.data;
};

export const listMyBorrowsApi = async () => {
  const res = await http.get<BorrowRecord[]>('/api/borrows/me');
  return res.data;
};

