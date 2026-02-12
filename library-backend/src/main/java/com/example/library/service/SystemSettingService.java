package com.example.library.service;

import com.example.library.dto.SystemSettingDtos;
import com.example.library.entity.SystemSetting;
import com.example.library.repository.SystemSettingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SystemSettingService {

    private final SystemSettingRepository systemSettingRepository;

    public SystemSettingService(SystemSettingRepository systemSettingRepository) {
        this.systemSettingRepository = systemSettingRepository;
    }

    public List<SystemSettingDtos.SettingResponse> listAll() {
        return systemSettingRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public SystemSettingDtos.SettingResponse getByKey(String key) {
        SystemSetting setting = systemSettingRepository.findByKey(key)
                .orElseThrow(() -> new IllegalArgumentException("系统设置不存在"));
        return toDto(setting);
    }

    @Transactional
    public SystemSettingDtos.SettingResponse update(String key, SystemSettingDtos.SettingRequest request) {
        SystemSetting setting = systemSettingRepository.findByKey(key)
                .orElseThrow(() -> new IllegalArgumentException("系统设置不存在"));
        setting.setValue(request.getValue());
        setting.setDescription(request.getDescription());
        systemSettingRepository.save(setting);
        return toDto(setting);
    }

    private SystemSettingDtos.SettingResponse toDto(SystemSetting setting) {
        SystemSettingDtos.SettingResponse dto = new SystemSettingDtos.SettingResponse();
        dto.setId(setting.getId());
        dto.setKey(setting.getKey());
        dto.setValue(setting.getValue());
        dto.setDescription(setting.getDescription());
        return dto;
    }
}

