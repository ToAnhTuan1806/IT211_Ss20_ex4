package com.example.ex4.repository;

import com.example.ex4.entity.StudentToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentTokenRepository extends JpaRepository<StudentToken, Long> {

    Optional<StudentToken> findByTokenString(String tokenString);

    List<StudentToken> findAllByStudentIdAndIsRevokedFalseAndIsExpiredFalse(Long studentId);
}