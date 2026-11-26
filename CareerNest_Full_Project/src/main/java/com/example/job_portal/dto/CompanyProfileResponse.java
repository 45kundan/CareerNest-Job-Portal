package com.example.job_portal.dto;

import com.example.job_portal.entity.User;

public record CompanyProfileResponse(Long id, String recruiterName, String email, String companyName,
    String website, String location, String description) {

    public static CompanyProfileResponse from(User user) {
        return new CompanyProfileResponse(user.getId(), user.getName(), user.getEmail(),
            user.getCompanyName(), user.getCompanyWebsite(), user.getCompanyLocation(),
                user.getCompanyDescription());
    }
}
