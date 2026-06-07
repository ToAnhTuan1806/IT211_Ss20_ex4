package com.example.ex4.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "enrollments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Sinh viên
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // Khóa học
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    // Số bài đã học
    @Column(name = "lessons_completed")
    private Integer lessonsCompleted;

    // Ngày đăng ký
    @Column(name = "enrolled_date")
    private LocalDate enrolledDate;
}