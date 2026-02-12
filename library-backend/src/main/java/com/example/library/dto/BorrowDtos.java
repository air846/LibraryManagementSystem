package com.example.library.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class BorrowDtos {

    @Data
    public static class BorrowRequest {
        @NotNull
        private Long bookId;
    }

    @Data
    public static class BorrowRecordResponse {
        private Long id;
        private Long bookId;
        private String bookTitle;
        private LocalDateTime borrowDate;
        private LocalDateTime dueDate;
        private LocalDateTime returnDate;
        private String status;
        private Integer renewCount;
    }
}

