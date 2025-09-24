package com.example.gateway.utils;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class JwtUtil {
    private static final String SECRET_KEY = "MySecretKeyForJwt";

    public void validateToken(String token) {
        Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes(StandardCharsets.UTF_8))
                .build()
                .parseClaimsJws(token);
    }
}
