package com.example.dps_backend.security;

import com.example.dps_backend.model.Users;
import com.example.dps_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    AuthenticationManager authenticationManager;

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SigninRequestDto request) {

        Users user = userRepository.findByUsername(request.getUsername()).orElse(null);
        if (user != null) {
            throw new RuntimeException("Username already exists");
        }

        user = Users.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .first_name("aaa")
                .last_name("bbb")
                .role("ADMIN")
                .created_at(LocalDateTime.now())
                .build();

        user = userRepository.save(user);
        SignupResponseDto signupResponseDto = new SignupResponseDto();
        signupResponseDto.setUserId(user.getId());
        signupResponseDto.setUsername(user.getUsername());

        return ResponseEntity.ok(signupResponseDto);
    }


    @PostMapping("/signin")
    public ResponseEntity<SigninResponseDto> signin(@RequestBody SigninRequestDto request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        Users user = (Users) authentication.getPrincipal();

        SigninResponseDto signinResponseDto = SigninResponseDto.builder()
                .username(user.getUsername())
                .role(user.getRole())
                .firstName(user.getFirst_name())
                .lastName(user.getLast_name())
                .accessToken("temp token")  // Token generation logic to be implemented
                .build();

        return ResponseEntity.ok(signinResponseDto);

    }

}
