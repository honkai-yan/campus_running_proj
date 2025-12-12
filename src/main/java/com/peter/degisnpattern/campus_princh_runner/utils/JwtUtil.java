package com.peter.degisnpattern.campus_princh_runner.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Component
public class JwtUtil {
    private final ObjectMapper objectMapper;
    private final SecretKey secret;
    private final String keyId;
    private final String issuer;
    private final String subject;

    JwtUtil(
            ObjectMapper objectMapper,
            @Value("${my-jwt.secret}") String secret,
            @Value("${my-jwt.key-id}") String keyId,
            @Value("${my-jwt.issuer}") String issuer,
            @Value("${my-jwt.subject}") String subject
    ) {
        this.objectMapper = objectMapper;
        this.secret = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.keyId = keyId;
        this.issuer = issuer;
        this.subject = subject;
    }

    public <T> String generateToken(T obj) {
        return Jwts.builder()
                .header()
                .keyId(keyId)
                .and()
                .claims()
                .subject(subject)
                .issuer(issuer)
                .and()
                .claim("data", obj)
                .signWith(secret)
                .compact();
    }

    public <T> T parseToken(String token, String claimName, Class<T> clazz) {
        System.out.println("解析token：" + token);

        try {
            Jws<Claims> jwt = Jwts.parser()
                    .requireIssuer(issuer)
                    .requireSubject(subject)
                    .verifyWith(secret)
                    .build()
                    .parseSignedClaims(token);

            Claims claims = jwt.getPayload();
            Object data = claims.get(claimName);

            if (data == null) return null;

            return objectMapper.convertValue(data, clazz);
        } catch (Exception e) {
            System.out.println("token解析失败：" + e.getMessage());
            return null;
        }
    }
}
