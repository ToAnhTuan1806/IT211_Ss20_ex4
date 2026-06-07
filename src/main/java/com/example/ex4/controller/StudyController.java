package com.example.ex4.controller;

import com.example.ex4.dto.response.*;
import com.example.ex4.service.StudyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/elearning/study")
@RequiredArgsConstructor
public class StudyController {

    private final StudyService studyService;

    @GetMapping("/my-progress")
    public ResponseEntity<ProgressResponse> myProgress() {
        return ResponseEntity.ok(studyService.myProgress());
    }

    @PostMapping("/{courseId}/claim-certificate")
    public ResponseEntity<CertificateResponse> claim(@PathVariable Long courseId) {
        return ResponseEntity.ok(studyService.claim(courseId));
    }
}