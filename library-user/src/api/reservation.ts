import http from './http';

export interface ReservationRecord {
  id: number;
  bookId: number;
  bookTitle: string;
  reservationDate: string;
  status: string;
}

export const createReservationApi = async (bookId: number) => {
  const res = await http.post<ReservationRecord>('/api/reservations', { bookId });
  return res.data;
};

export const cancelReservationApi = async (id: number) => {
  const res = await http.post<ReservationRecord>(`/api/reservations/${id}/cancel`);
  return res.data;
};

export const listMyReservationsApi = async () => {
  const res = await http.get<ReservationRecord[]>('/api/reservations/me');
  return res.data;
};

