package com.example.lii_shop.entity;

import lombok.Data;
import java.util.List;

@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private Integer active;
    private List<Role> roles;  // 用于存储用户角色
}