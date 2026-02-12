package com.example.library.controller;

import com.example.library.dto.SystemSettingDtos;
import com.example.library.service.SystemSettingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/settings")
@PreAuthorize("hasRole('ADMIN')")
public class SystemSettingController {

    private final SystemSettingService systemSettingService;

    public SystemSettingController(SystemSettingService systemSettingService) {
        this.systemSettingService = systemSettingService;
    }

    @GetMapping
    public ResponseEntity<List<SystemSettingDtos.SettingResponse>> listAll() {
        return ResponseEntity.ok(systemSettingService.listAll());
    }

    @GetMapping("/{key}")
    public ResponseEntity<SystemSettingDtos.SettingResponse> getByKey(@PathVariable String key) {
        return ResponseEntity.ok(systemSettingService.getByKey(key));
    }

    @PutMapping("/{key}")
    public ResponseEntity<SystemSettingDtos.SettingResponse> update(@PathVariable String key,
                                                                    @Validated @RequestBody SystemSettingDtos.SettingRequest request) {
        return ResponseEntity.ok(systemSettingService.update(key, request));
    }
}

