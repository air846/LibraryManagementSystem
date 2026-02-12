import http from './http';

export interface ReservationRecord {
  id: number;
  bookId: number;
  bookTitle: string;
  reservationDate: string;
  status: string;
}

export const fetchReservations = async () => {
  const res = await http.get<ReservationRecord[]>('/api/reservations');
  return res.data;
};

