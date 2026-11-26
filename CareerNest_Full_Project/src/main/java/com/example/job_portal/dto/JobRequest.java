package com.example.job_portal.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record JobRequest(
    @NotBlank
    @Size(max = 120)
    String title,
    @NotBlank
    @Size(max = 120)
    String companyName,
    @NotBlank
    @Size(max = 120)
    String location,
    @DecimalMin("0.0")
    BigDecimal salary,
    @NotBlank
    @Size(max = 5000)
    String description) {
}
