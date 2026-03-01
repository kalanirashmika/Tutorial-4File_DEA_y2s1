package com.nsbm.studenthub.controller;

import com.nsbm.studenthub.dto.AuthResponse;
import com.nsbm.studenthub.dto.LoginRequest;
import com.nsbm.studenthub.dto.MessageResponse;
import com.nsbm.studenthub.dto.RegisterRequest;
import com.nsbm.studenthub.security.JwtUtil;
import com.nsbm.studenthub.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    // Register a new user
    @PostMapping("/register")
    public ResponseEntity<MessageResponse> register(@Valid @RequestBody RegisterRequest request) {
        userService.registerUser(request.getUsername(), request.getPassword(), request.getRoles());
        return new ResponseEntity<>(
                new MessageResponse("User registered successfully!"),
                HttpStatus.CREATED);
    }

    // Login and get JWT token
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtUtil.generateToken(authentication);

        return ResponseEntity.ok(new AuthResponse(jwt, request.getUsername()));
    }
}
