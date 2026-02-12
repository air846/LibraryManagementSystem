package com.example.library.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class ReservationDtos {

    @Data
    public static class ReservationRequest {
        @NotNull
        private Long bookId;
    }

    @Data
    public static class ReservationResponse {
        private Long id;
        private Long bookId;
        private String bookTitle;
        private LocalDateTime reservationDate;
        private String status;
    }
}

