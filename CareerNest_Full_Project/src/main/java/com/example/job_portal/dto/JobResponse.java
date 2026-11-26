package com.example.job_portal.dto;

import com.example.job_portal.entity.Job;
import java.math.BigDecimal;

public record JobResponse(Long id, String title, String companyName, String location, BigDecimal salary,
    String description, Long recruiterId, String status) {

    public static JobResponse from(Job j) {
        return new JobResponse(j.getId(), j.getTitle(), j.getCompanyName(), j.getLocation(), j.getSalary(),
            j.getDescription(), j.getRecruiter().getId(), j.getStatus());
    }
}
