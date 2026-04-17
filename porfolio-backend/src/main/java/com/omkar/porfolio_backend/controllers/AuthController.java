package com.omkar.porfolio_backend.controllers;

import com.omkar.porfolio_backend.Entity.LoginRequest;

import com.omkar.porfolio_backend.Security.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;




    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request) {

        System.out.println("USERNAME = " + request.getUsername());

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );
        } catch (Exception e) {
            e.printStackTrace();   // 🔥 THIS IS CRITICAL
            throw e;
        }

        System.out.println("hi form login");

        String token = JwtUtil.generateToken(request.getUsername());
        return ResponseEntity.ok(token);
    }

}
