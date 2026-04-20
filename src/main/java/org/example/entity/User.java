package org.example.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String name;
    private String phone;
    private String address;
    private Integer role; // 1学生 2商家 3配送员 4管理员
    private LocalDateTime createTime;
}