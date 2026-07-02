package com.example.lii_shop.entity;

import lombok.Data;

@Data
public class Role {
    private Integer id;
    private String role;  // 如 ROLE_admin, ROLE_normal
}