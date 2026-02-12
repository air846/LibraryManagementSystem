package com.example.library.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

public class BookDtos {

    @Data
    public static class BookRequest {
        @NotBlank
        private String title;
        private String author;
        private String isbn;
        private String description;
        @NotNull
        private Long categoryId;
        @NotNull
        private Integer totalCopies;
        private Integer availableCopies;
        private LocalDate publishDate;
        private String coverImage;
    }

    @Data
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private String description;
        private Long categoryId;
        private String categoryName;
        private Integer totalCopies;
        private Integer availableCopies;
        private LocalDate publishDate;
        private String coverImage;
    }
}

