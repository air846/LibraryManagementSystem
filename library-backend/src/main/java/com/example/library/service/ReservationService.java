package com.example.library.service;

import com.example.library.dto.ReservationDtos;
import com.example.library.entity.Book;
import com.example.library.entity.Reservation;
import com.example.library.entity.User;
import com.example.library.repository.BookRepository;
import com.example.library.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              BookRepository bookRepository) {
        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional
    public ReservationDtos.ReservationResponse create(User user, Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("图书不存在"));

        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setBook(book);
        reservation.setReservationDate(LocalDateTime.now());
        reservation.setStatus("PENDING");

        reservationRepository.save(reservation);
        return toDto(reservation);
    }

    @Transactional
    public ReservationDtos.ReservationResponse cancel(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("预约记录不存在"));
        if (!"PENDING".equals(reservation.getStatus())) {
            throw new IllegalStateException("当前状态不可取消");
        }
        reservation.setStatus("CANCELLED");
        reservationRepository.save(reservation);
        return toDto(reservation);
    }

    public List<ReservationDtos.ReservationResponse> listByUser(User user) {
        return reservationRepository.findByUser(user)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<ReservationDtos.ReservationResponse> listAll() {
        return reservationRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private ReservationDtos.ReservationResponse toDto(Reservation reservation) {
        ReservationDtos.ReservationResponse dto = new ReservationDtos.ReservationResponse();
        dto.setId(reservation.getId());
        dto.setBookId(reservation.getBook().getId());
        dto.setBookTitle(reservation.getBook().getTitle());
        dto.setReservationDate(reservation.getReservationDate());
        dto.setStatus(reservation.getStatus());
        return dto;
    }
}

