package com.example.library.controller;

import com.example.library.dto.ReservationDtos;
import com.example.library.entity.User;
import com.example.library.service.ReservationService;
import com.example.library.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final UserService userService;

    public ReservationController(ReservationService reservationService, UserService userService) {
        this.reservationService = reservationService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ReservationDtos.ReservationResponse> create(@Validated @RequestBody ReservationDtos.ReservationRequest request) {
        User user = userService.getCurrentUser();
        return ResponseEntity.ok(reservationService.create(user, request.getBookId()));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ReservationDtos.ReservationResponse> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.cancel(id));
    }

    @GetMapping("/me")
    public ResponseEntity<List<ReservationDtos.ReservationResponse>> myReservations() {
        User user = userService.getCurrentUser();
        return ResponseEntity.ok(reservationService.listByUser(user));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ReservationDtos.ReservationResponse>> listAll() {
        return ResponseEntity.ok(reservationService.listAll());
    }
}

