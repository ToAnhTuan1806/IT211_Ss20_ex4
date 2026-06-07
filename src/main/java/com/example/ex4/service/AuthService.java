package com.example.ex4.service;

import com.example.ex4.dto.request.*;
import com.example.ex4.dto.response.JwtResponse;
import com.example.ex4.entity.*;
import com.example.ex4.repository.*;
import com.example.ex4.security.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authManager;
    private final StudentRepository studentRepository;
    private final StudentTokenRepository tokenRepository;
    private final JwtService jwtService;

    public JwtResponse login(LoginRequest request) {
        // Xác thực
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        Student student = studentRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Sinh viên không tồn tại"));

        String access = jwtService.createAccess(student);
        String refresh = jwtService.createRefresh(student);

        saveToken(refresh, student);

        return JwtResponse.builder()
                .accessToken(access)
                .refreshToken(refresh)
                .tokenType("Bearer")
                .build();
    }

    public JwtResponse refresh(RefreshRequest request) {
        String refresh = request.getRefreshToken();

        // Check DB
        StudentToken token = tokenRepository.findByTokenString(refresh)
                .filter(t -> !t.getIsRevoked())
                .filter(t -> !t.getIsExpired())
                .orElseThrow(() -> new RuntimeException("Refresh token không hợp lệ"));

        if (!jwtService.valid(refresh)) {
            token.setIsExpired(true);
            tokenRepository.save(token);
            throw new RuntimeException("Refresh token hết hạn");
        }

        Student student = token.getStudent();

        String access = jwtService.createAccess(student);

        return JwtResponse.builder()
                .accessToken(access)
                .refreshToken(refresh)
                .tokenType("Bearer")
                .build();
    }

    public void logout() {
        StudentPrincipal principal = (StudentPrincipal) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        List<StudentToken> tokens = tokenRepository
                .findAllByStudentIdAndIsRevokedFalseAndIsExpiredFalse(principal.getId());

        // Revoke bằng stream
        List<StudentToken> revoked = tokens.stream()
                .peek(t -> {
                    t.setIsRevoked(true);
                    t.setIsExpired(true);
                })
                .toList();

        tokenRepository.saveAll(revoked);

        // Xóa context
        SecurityContextHolder.clearContext();
    }

    private void saveToken(String refresh, Student student) {
        StudentToken token = StudentToken.builder()
                .tokenString(refresh)
                .isRevoked(false)
                .isExpired(false)
                .student(student)
                .build();

        tokenRepository.save(token);
    }
}