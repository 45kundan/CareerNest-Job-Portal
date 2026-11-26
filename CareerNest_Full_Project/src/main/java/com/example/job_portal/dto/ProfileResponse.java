package com.example.job_portal.dto;

import com.example.job_portal.entity.User;

public record ProfileResponse(Long id, String name, String email, String phone, String location,
    String skills, String education, String experience, String resumeOriginalName, boolean resumeUploaded) {

    public static ProfileResponse from(User u) {
        return new ProfileResponse(u.getId(), u.getName(), u.getEmail(), u.getPhone(), u.getLocation(),
            u.getSkills(), u.getEducation(), u.getExperience(), u.getResumeOriginalName(),
                u.getResumeStoredName() != null && !u.getResumeStoredName().isBlank());
    }
}
