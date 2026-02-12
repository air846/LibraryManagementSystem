package com.example.library.entity;

import lombok.Data;

import javax.persistence.*;

@Data
@Entity
@Table(name = "system_setting")
public class SystemSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "setting_key", nullable = false, unique = true, length = 100)
    private String key;

    @Column(name = "setting_value", length = 500)
    private String value;

    @Column(length = 255)
    private String description;
}

