package com.example.job_portal.controller;

import com.example.job_portal.dto.CompanyProfileRequest;
import com.example.job_portal.dto.CompanyProfileResponse;
import com.example.job_portal.service.CompanyProfileService;
import com.example.job_portal.util.SessionUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/company-profile")
public class CompanyProfileController {
    private final CompanyProfileService companyProfileService;

    public CompanyProfileController(CompanyProfileService companyProfileService) {
        this.companyProfileService = companyProfileService;
    }

    @GetMapping
    public CompanyProfileResponse get(HttpServletRequest request) {
        SessionUtil.role(request, "RECRUITER");
        return companyProfileService.get(SessionUtil.userId(request));
    }

    @PutMapping
    public CompanyProfileResponse save(
        @Valid
        @RequestBody
        CompanyProfileRequest body, HttpServletRequest request) {
        SessionUtil.role(request, "RECRUITER");
        return companyProfileService.save(SessionUtil.userId(request), body);
    }
}
