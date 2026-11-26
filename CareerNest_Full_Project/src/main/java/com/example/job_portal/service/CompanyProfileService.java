package com.example.job_portal.service;

import com.example.job_portal.dto.CompanyProfileRequest;
import com.example.job_portal.dto.CompanyProfileResponse;
import com.example.job_portal.entity.User;
import com.example.job_portal.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class CompanyProfileService {
    private final UserRepository users;

    public CompanyProfileService(UserRepository users) {
        this.users = users;
    }

    public CompanyProfileResponse get(Long recruiterId) {
        return CompanyProfileResponse.from(findRecruiter(recruiterId));
    }

    @Transactional
    public CompanyProfileResponse save(Long recruiterId, CompanyProfileRequest request) {
        User recruiter = findRecruiter(recruiterId);
        if (request.recruiterName() != null && !request.recruiterName().isBlank()) {
            recruiter.setName(request.recruiterName().trim());
        }
        recruiter.setCompanyName(clean(request.companyName()));
        recruiter.setCompanyWebsite(clean(request.website()));
        recruiter.setCompanyLocation(clean(request.location()));
        recruiter.setCompanyDescription(clean(request.description()));
        return CompanyProfileResponse.from(users.save(recruiter));
    }

    private User findRecruiter(Long recruiterId) {
        User user = users.findById(recruiterId).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Recruiter account not found"));
        if (!"RECRUITER".equals(user.getRole())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Recruiter access required");
        }
        return user;
    }

    private String clean(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
