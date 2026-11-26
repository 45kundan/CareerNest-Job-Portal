package com.example.job_portal.controller;

import com.example.job_portal.dto.ApplicationResponse;
import com.example.job_portal.dto.StatusRequest;
import com.example.job_portal.service.ApplicationService;
import com.example.job_portal.service.ResumeService;
import com.example.job_portal.util.SessionUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applicationService;
    private final ResumeService resumeService;

    public ApplicationController(ApplicationService applicationService, ResumeService resumeService) {
        this.applicationService = applicationService;
        this.resumeService = resumeService;
    }
    @PostMapping("/{jobId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse apply(
        @PathVariable
        Long jobId, HttpServletRequest request) {
        SessionUtil.role(request, "JOB_SEEKER");
        return applicationService.apply(jobId, SessionUtil.userId(request));
    }

    @GetMapping("/my")
    public List<ApplicationResponse> myApplications(HttpServletRequest request) {
        SessionUtil.role(request, "JOB_SEEKER");
        return applicationService.mine(SessionUtil.userId(request));
    }

    @GetMapping("/recruiter")
    public List<ApplicationResponse> recruiterApplicants(HttpServletRequest request) {
        SessionUtil.role(request, "RECRUITER");
        return applicationService.recruiterApplicants(SessionUtil.userId(request));
    }

    @GetMapping("/{applicationId}/resume")
    public ResponseEntity<Resource> applicantResume(
        @PathVariable
        Long applicationId, HttpServletRequest request) {
        SessionUtil.role(request, "RECRUITER");
        return resumeService.downloadForRecruiter(applicationId, SessionUtil.userId(request));
    }

    @PatchMapping("/{applicationId}/status")
    public ApplicationResponse updateStatus(
        @PathVariable
        Long applicationId,
        @Valid
        @RequestBody
        StatusRequest body, HttpServletRequest request) {
        SessionUtil.role(request, "RECRUITER");
        return applicationService.updateStatus(applicationId, SessionUtil.userId(request), body.status());
    }
}
