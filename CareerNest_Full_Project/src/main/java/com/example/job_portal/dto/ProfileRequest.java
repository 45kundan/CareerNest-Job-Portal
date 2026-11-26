package com.example.job_portal.dto;

import jakarta.validation.constraints.Size;

public record ProfileRequest(
    @Size(max = 120)
    String name,
    @Size(max = 30)
    String phone,
    @Size(max = 160)
    String location,
    @Size(max = 2000)
    String skills,
    @Size(max = 2000)
    String education,
    @Size(max = 2000)
    String experience) {
}
