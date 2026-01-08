package com.example.login_register.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

    // Secret key (later we'll put it in application.yml)
    private static final Key key =
            Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // Token expiration time (24 hours)
    private static final long EXPIRATION_TIME =
            1000 * 60 * 60 * 24;

    // generate Token
    public static String generateToken(String email) {

        return Jwts.builder()
                .setSubject(email) // putting email as inside the token
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + EXPIRATION_TIME)
                )
                .signWith(key)
                .compact();
    }

    // get email from token
    public static String extractEmail(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // validate token
    public static boolean isTokenValid(String token) {
        try {
            extractEmail(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}
