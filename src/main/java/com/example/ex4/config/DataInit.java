package com.example.ex4.config;

import com.example.ex4.entity.*;
import com.example.ex4.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInit implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (studentRepository.findByEmail("student@gmail.com").isPresent()) {
            return;
        }

        Student student = Student.builder()
                .email("student@gmail.com")
                .password(passwordEncoder.encode("123456"))
                .fullName("Nguyen Van A")
                .isActive(true)
                .build();

        studentRepository.save(student);

        Course javaCourse = Course.builder()
                .title("Java Backend")
                .totalLessons(10)
                .build();

        Course springCourse = Course.builder()
                .title("Spring Security")
                .totalLessons(8)
                .build();

        Course reactCourse = Course.builder()
                .title("React Basic")
                .totalLessons(12)
                .build();

        courseRepository.saveAll(List.of(javaCourse, springCourse, reactCourse));

        List<Enrollment> enrollments = List.of(
                Enrollment.builder()
                        .student(student)
                        .course(javaCourse)
                        .lessonsCompleted(10)
                        .enrolledDate(LocalDate.now())
                        .build(),

                Enrollment.builder()
                        .student(student)
                        .course(springCourse)
                        .lessonsCompleted(8)
                        .enrolledDate(LocalDate.now())
                        .build(),

                Enrollment.builder()
                        .student(student)
                        .course(reactCourse)
                        .lessonsCompleted(5)
                        .enrolledDate(LocalDate.now())
                        .build()
        );

        enrollmentRepository.saveAll(enrollments);
    }
}