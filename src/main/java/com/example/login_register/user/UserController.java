package com.example.login_register.user;

import com.example.login_register.config.JwtUtil;
import com.example.login_register.user.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    // =====================
    // Constructor ← Spring automatically injection
    // =====================
    public UserController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // =====================
    // 1️⃣ Register API
    // =====================
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {

        // check if email already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            ErrorResponse error = new ErrorResponse(
                    "Email already exists",
                    null,
                    LocalDateTime.now()
            );
            return ResponseEntity.badRequest().body(error);
        }

        // create new User object from dto
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        // convert User to UserResponse
        UserResponse response = new UserResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail()
        );

        return ResponseEntity.ok(response);
    }

    // =====================
    // 2️⃣ Login API
    // =====================
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            ErrorResponse error = new ErrorResponse(
                    "Invalid email or password",
                    null,
                    LocalDateTime.now()
            );
            return ResponseEntity.status(401).body(error);
        }

        UserResponse response = new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );

        String token = JwtUtil.generateToken(user.getEmail());

        return ResponseEntity.ok(
            new LoginResponse(
                response,
                token
            )
        );
    }

    // =====================
    // 3️⃣ Get All Users API
    // =====================
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        List<UserResponse> users = userRepository.findAll()
                .stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername(), u.getEmail()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(users);
    }
}
