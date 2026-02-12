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

export const fetchBookDetail = async (id: number) => {
  const res = await http.get<Book>(`/api/books/${id}`);
  return res.data;
};

