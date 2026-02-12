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

export const fetchBorrowRecords = async () => {
  const res = await http.get<BorrowRecord[]>('/api/borrows');
  return res.data;
};

