import http from './http';

export interface Book {
  id: number;
  title: string;
  author?: string;
  isbn?: string;
  description?: string;
  categoryId?: number;
  categoryName?: string;
  totalCopies?: number;
  availableCopies?: number;
  publishDate?: string;
  coverImage?: string;
}

export interface PageResult<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
}

export const fetchBooks = async (params: { keyword?: string; categoryId?: number; page?: number; size?: number }) => {
  const res = await http.get<PageResult<Book>>('/api/books', { params });
  return res.data;
};

export const createBook = async (data: Partial<Book> & { categoryId: number; totalCopies: number }) => {
  const res = await http.post<Book>('/api/books', data);
  return res.data;
};

export const updateBook = async (id: number, data: Partial<Book> & { categoryId: number; totalCopies: number }) => {
  const res = await http.put<Book>(`/api/books/${id}`, data);
  return res.data;
};

export const deleteBook = async (id: number) => {
  await http.delete(`/api/books/${id}`);
};

