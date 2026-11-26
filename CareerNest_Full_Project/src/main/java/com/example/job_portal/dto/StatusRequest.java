package com.example.job_portal.dto;

import com.example.job_portal.entity.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

public record StatusRequest(
    @NotNull
    ApplicationStatus status) {
}
