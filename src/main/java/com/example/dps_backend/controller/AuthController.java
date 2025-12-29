package com.example.dps_backend.controller;

import com.example.dps_backend.config.JwtUtil;
import com.example.dps_backend.model.AuthRequest;
import com.example.dps_backend.model.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
        if (authentication.isAuthenticated()) {
            // In a real application, you would generate a JWT or session here
            AuthResponse authResponse = new AuthResponse("User authenticated successfully");
            String token = jwtUtil.generateToken(authRequest.getUsername());;
            return ResponseEntity.ok(new AuthResponse(token));
        } else {
            AuthResponse authResponse = new AuthResponse("Authentication failed");
            return ResponseEntity.status(401).body(authResponse);
        }
    }
}
