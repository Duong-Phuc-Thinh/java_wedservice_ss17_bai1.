package com.example.movieticket;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.SecretKey;

public class MovieTicketJwtExample {

    private static final String SECRET =
        "movie-ticket-secret-key-with-at-least-32-bytes";

    public static void main(String[] args) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", 123L);
        claims.put("roles", List.of("USER"));

        Date now = new Date();
        Date expiration = new Date(now.getTime() + 3600 * 1000);

        String jwtToken = Jwts.builder()
            .claims(claims)
            .subject("user@movieticket.com")
            .issuedAt(now)
            .expiration(expiration)
            .signWith(key)
            .compact();

        System.out.println("Generated JWT: " + jwtToken);

        Claims verifiedClaims = Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(jwtToken)
            .getPayload();

        String subject = verifiedClaims.getSubject();
        Number userId = verifiedClaims.get("userId", Number.class);
        List<?> roles = verifiedClaims.get("roles", List.class);

        System.out.println("JWT is valid and verified!");
        System.out.println("Subject: " + subject);
        System.out.println("User ID: " + userId.longValue());
        System.out.println("Roles: " + roles);
    }
}
