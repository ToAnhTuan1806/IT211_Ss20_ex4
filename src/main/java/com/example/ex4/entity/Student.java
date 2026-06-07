package com.example.ex4.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Email đăng nhập
    @Column(nullable = false, unique = true)
    private String email;

    // Mật khẩu mã hóa
    @Column(nullable = false)
    private String password;

    // Họ tên
    @Column(name = "full_name")
    private String fullName;

    // Trạng thái
    @Column(name = "is_active")
    private Boolean isActive;
}