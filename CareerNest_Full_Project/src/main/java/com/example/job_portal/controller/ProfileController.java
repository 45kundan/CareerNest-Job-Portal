package com.example.job_portal.controller;

import com.example.job_portal.dto.ProfileRequest;
import com.example.job_portal.dto.ProfileResponse;
import com.example.job_portal.service.ProfileService;
import com.example.job_portal.util.SessionUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ProfileResponse get(HttpServletRequest request) {
        SessionUtil.role(request, "JOB_SEEKER");
        return profileService.get(SessionUtil.userId(request));
    }

    @PutMapping
    public ProfileResponse save(
        @Valid
        @RequestBody
        ProfileRequest body, HttpServletRequest request) {
        SessionUtil.role(request, "JOB_SEEKER");
        return profileService.save(SessionUtil.userId(request), body);
    }

    @PostMapping(value = "/resume", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ProfileResponse uploadResume(
        @RequestParam("file")
        MultipartFile file, HttpServletRequest request) {
        SessionUtil.role(request, "JOB_SEEKER");
        return profileService.uploadResume(SessionUtil.userId(request), file);
    }

    @GetMapping("/resume")
    public ResponseEntity<Resource> downloadOwnResume(HttpServletRequest request) {
        SessionUtil.role(request, "JOB_SEEKER");
        return profileService.downloadOwnResume(SessionUtil.userId(request));
    }
}
