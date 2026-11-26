package com.example.job_portal.dto;

import jakarta.validation.constraints.Size;

public record CompanyProfileRequest(
    @Size(max = 120)
    String recruiterName,
    @Size(max = 160)
    String companyName,
    @Size(max = 255)
    String website,
    @Size(max = 160)
    String location,
    @Size(max = 3000)
    String description) {
}
