package com.example.job_portal.dto;

import com.example.job_portal.entity.ApplicationStatus;
import com.example.job_portal.entity.JobApplication;
import java.time.LocalDateTime;

public record ApplicationResponse(Long id, Long jobId, String jobTitle, String companyName,
    String applicantName, String applicantEmail, LocalDateTime appliedAt, ApplicationStatus status,
        String applicantPhone, String applicantSkills, String applicantEducation,
            String applicantExperience, boolean resumeAvailable) {

    public static ApplicationResponse from(JobApplication a) {
        var u = a.getApplicant();
        return new ApplicationResponse(a.getId(), a.getJob().getId(), a.getJob().getTitle(),
            a.getJob().getCompanyName(), u.getName(), u.getEmail(), a.getAppliedAt(), a.getStatus(),
                u.getPhone(), u.getSkills(), u.getEducation(), u.getExperience(),
                    u.getResumeStoredName() != null && !u.getResumeStoredName().isBlank());
    }
}
