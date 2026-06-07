package com.example.ex4.security;

import com.example.ex4.entity.Student;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.access-token-expiration}")
    private Long accessTime;

    @Value("${jwt.refresh-token-expiration}")
    private Long refreshTime;

    private SecretKey key() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String createAccess(Student student) {
        return Jwts.builder()
                .subject(student.getEmail())
                .claim("studentId", student.getId())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + accessTime))
                .signWith(key())
                .compact();
    }

    public String createRefresh(Student student) {
        return Jwts.builder()
                .subject(student.getEmail())
                .claim("studentId", student.getId())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + refreshTime))
                .signWith(key())
                .compact();
    }

    public String getEmail(String token) {
        return claims(token).getSubject();
    }

    public boolean valid(String token) {
        try {
            claims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Claims claims(String token) {
        return Jwts.parser()
                .verifyWith(key())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}