package com.example.dps_backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Users implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "username", length = 12, nullable = false, unique = true)
    private String username;

    @Column(name = "password", length = 12, nullable = false)
    private String password;

    @Column(name = "role", length = 10, nullable = false)
    private String role;

    @Column(name = "first_name", length = 25)
    private String first_name;

    @Column(name = "last_name", length = 25)
    private String last_name;

    @Column(name = "mobile_no", length = 12)
    private String mobile_no;

    @Column(name = "aadhar_card", length = 12)
    private String aadhar_card;

    @Column(name = "city", length = 25)
    private String city;

    @Column(name = "area", length = 25)
    private String area;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 10)
    private Gender gender;

    @Column(name = "created_at")
    private LocalDateTime created_at;

    @Column(name = "last_login_at")
    private LocalDateTime last_login_at;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Doctor doctor;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Patient patient;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    public enum Gender {
        MALE,
        FEMALE,
        OTHER
    }

    public enum Role {
        ADMIN,
        DOCTOR,
        PATIENT,
        RECEPTIONIST
    }
}

