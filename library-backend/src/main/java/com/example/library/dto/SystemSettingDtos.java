package com.example.library.dto;

import lombok.Data;

public class SystemSettingDtos {

    @Data
    public static class SettingResponse {
        private Long id;
        private String key;
        private String value;
        private String description;
    }

    @Data
    public static class SettingRequest {
        private String value;
        private String description;
    }
}

