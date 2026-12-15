package com.tigerkinchiu.shop_api.user.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "permissions")
@Getter
@Setter
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 64, unique = true)
    private String code;          // user:read / user:write / ...

    @Column(nullable = false, length = 64)
    private String name;

    @Column(nullable = false, length = 32)
    private String resource;      // user / role / product / ...

    @Column(nullable = false, length = 32)
    private String action;        // read / write / delete

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = Instant.now();
    }
}