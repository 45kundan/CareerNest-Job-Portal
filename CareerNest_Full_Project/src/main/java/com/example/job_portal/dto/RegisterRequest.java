package com.example.job_portal.dto;

import jakarta.validation.constraints.*;

public record RegisterRequest(
    @NotBlank
    @Size(max = 120)
    String name,
    @NotBlank
    @Email
    @Size(max = 180)
    String email,
    @NotBlank
    @Size(min = 6, max = 100)
    String password,
    @NotBlank
    String role) {
}
