package com.example.job_portal.dto;

import jakarta.validation.constraints.*;

public record AuthRequest(
    @NotBlank
    String email,
    @NotBlank
    String password) {
}
