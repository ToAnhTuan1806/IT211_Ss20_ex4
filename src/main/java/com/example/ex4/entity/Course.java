package com.example.ex4.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tên khóa học
    @Column(nullable = false)
    private String title;

    // Tổng số bài
    @Column(name = "total_lessons")
    private Integer totalLessons;
}