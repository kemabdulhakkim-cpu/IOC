package com.ioc.training.studentmanagement.controller;

import com.ioc.training.studentmanagement.dto.AuthResponse;
import com.ioc.training.studentmanagement.dto.LoginRequest;
import com.ioc.training.studentmanagement.dto.RegisterRequest;
import com.ioc.training.studentmanagement.model.AppUser;
import com.ioc.training.studentmanagement.repository.UserRepository;
import com.ioc.training.studentmanagement.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository users; private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager; private final JwtService jwtService;
    public AuthController(UserRepository users, PasswordEncoder encoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.users = users; this.encoder = encoder; this.authenticationManager = authenticationManager; this.jwtService = jwtService;
    }
    @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        String email = request.email().toLowerCase().trim();
        if (users.existsByEmail(email)) return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Email is already registered"));
        AppUser saved = users.save(new AppUser(request.name().trim(), email, encoder.encode(request.password()), "ROLE_USER"));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", saved.getId(), "name", saved.getName(), "email", saved.getEmail(), "message", "Registration successful. Please log in."));
    }
    @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        String email = request.email().toLowerCase().trim();
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, request.password()));
        var principal = User.withUsername(email).password("").authorities("ROLE_USER").build();
        return new AuthResponse(jwtService.generateToken(principal), "Bearer", email, "Login successful");
    }
}
