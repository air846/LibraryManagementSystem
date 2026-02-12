package com.example.library.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

public class AuthDtos {

    @Data
    public static class LoginRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
    }

    @Data
    public static class RegisterRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
        private String fullName;
        private String email;
    }

    @Data
    public static class AuthResponse {
        private String token;
        private String username;
        private String role;
    }
}

