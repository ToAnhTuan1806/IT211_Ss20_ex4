package com.example.ex4.service;

import com.example.ex4.client.CertificateClient;
import com.example.ex4.dto.request.CertificateRequest;
import com.example.ex4.dto.response.*;
import com.example.ex4.entity.Enrollment;
import com.example.ex4.exception.CourseNotCompletedException;
import com.example.ex4.repository.EnrollmentRepository;
import com.example.ex4.security.StudentPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudyService {

    private final EnrollmentRepository enrollmentRepository;
    private final CertificateClient certificateClient;

    public ProgressResponse myProgress() {
        StudentPrincipal principal = getStudent();

        List<Enrollment> enrollments = enrollmentRepository.findAllByStudentId(principal.getId());

        Integer totalLessons = enrollments.stream()
                .map(Enrollment::getLessonsCompleted)
                .reduce(0, Integer::sum);

        List<String> completedCourses = enrollments.stream()
                .filter(this::isCompleted)
                .map(enrollment -> enrollment.getCourse().getTitle())
                .toList();

        return ProgressResponse.builder()
                .totalLessonsCompleted(totalLessons)
                .completedCourses(completedCourses)
                .build();
    }

    public CertificateResponse claim(Long courseId) {
        StudentPrincipal principal = getStudent();

        Enrollment enrollment = enrollmentRepository
                .findByStudentIdAndCourseId(principal.getId(), courseId)
                .orElseThrow(() -> new RuntimeException("Chưa đăng ký khóa học"));

        if (!isCompleted(enrollment)) {
            throw new CourseNotCompletedException("Khóa học chưa hoàn thành 100%");
        }

        CertificateRequest request = CertificateRequest.builder()
                .studentName(principal.getStudent().getFullName())
                .courseTitle(enrollment.getCourse().getTitle())
                .build();

        CertificateApiResponse apiResponse = certificateClient.create(request);

        return CertificateResponse.builder()
                .message("Nhận chứng chỉ thành công")
                .certificateUrl(apiResponse.getCertificateUrl())
                .build();
    }

    private boolean isCompleted(Enrollment enrollment) {
        return enrollment.getLessonsCompleted() >= enrollment.getCourse().getTotalLessons();
    }

    private StudentPrincipal getStudent() {
        return (StudentPrincipal) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }
}