package com.example.dps_backend.security;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SigninResponseDto {
    private String accessToken;
    private String username;
    private String role;
    private String firstName;
    private String lastName;
}
