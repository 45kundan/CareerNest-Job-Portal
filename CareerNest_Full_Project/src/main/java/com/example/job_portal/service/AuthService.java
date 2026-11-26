package com.example.job_portal.service;

import com.example.job_portal.dto.*;
import com.example.job_portal.entity.User;
import com.example.job_portal.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public UserResponse register(RegisterRequest r) {
        String role = r.role().trim().toUpperCase();
        if (!role.equals("RECRUITER") && !role.equals("JOB_SEEKER")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid role");
        if (users.existsByEmailIgnoreCase(r.email())) throw new ResponseStatusException(HttpStatus.CONFLICT,
            "Email already registered");
        User u = new User();
        u.setName(r.name().trim());
        u.setEmail(r.email().trim().toLowerCase());
        u.setPassword(encoder.encode(r.password()));
        u.setRole(role);
        return UserResponse.from(users.save(u));
    }

    public User authenticate(AuthRequest r) {
        User u = users.findByEmailIgnoreCase(r.email().trim()).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));
        if (!encoder.matches(r.password(),
            u.getPassword())) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                "Invalid email or password");
        return u;
    }
}
