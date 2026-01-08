package com.example.login_register.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    
    @SuppressWarnings("null")
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // 1️⃣ Reading Authorization Header
        String authHeader = request.getHeader("Authorization");

        // 2️⃣ Checking for Bearer Token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            // There is no token, proceed to the next filter
            filterChain.doFilter(request, response);
            return;
        }

        // 3️⃣ Getting the token
        String token = authHeader.substring(7);

        // 4️⃣ Validating the token
        if (!JwtUtil.isTokenValid(token)) {
            filterChain.doFilter(request, response);
            return;
        }

        // 5️⃣ Get user details from token by extracting email
        String email = JwtUtil.extractEmail(token);

        // 6️⃣ Creating Authentication Object
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        Collections.emptyList()
                );

        authentication.setDetails(
                new WebAuthenticationDetailsSource().buildDetails(request)
        );

        // 7️⃣ Setting the user in SecurityContext
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 8️⃣ allowing the request to reach the Controller
        filterChain.doFilter(request, response);
    }
}
