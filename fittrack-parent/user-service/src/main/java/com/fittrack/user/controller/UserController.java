package com.fittrack.user.controller;

import com.fittrack.user.model.User;
import com.fittrack.user.repository.UserRepository;
import com.fittrack.user.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        // In production, ALWAYS hash passwords using BCryptPasswordEncoder
        user.setRole(user.getRole() == null ? "USER" : user.getRole());
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        Optional<User> userOpt = userRepository.findByEmail(loginRequest.getEmail());

        if (userOpt.isPresent() && userOpt.get().getPassword().equals(loginRequest.getPassword())) {
            User user = userOpt.get();
            String token = jwtUtil.generateToken(user.getId(), user.getRole());
            return ResponseEntity.ok(Map.of("token", token, "userId", user.getId()));
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}