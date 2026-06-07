package com.example.ex4.security;

import com.example.ex4.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceCustom implements UserDetailsService {

    private final StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String email) {
        // Tìm sinh viên
        return studentRepository.findByEmail(email)
                .map(StudentPrincipal::new)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy sinh viên"));
    }
}