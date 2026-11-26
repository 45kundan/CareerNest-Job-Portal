package com.example.job_portal.service;

import com.example.job_portal.dto.ProfileRequest;
import com.example.job_portal.dto.ProfileResponse;
import com.example.job_portal.entity.User;
import com.example.job_portal.repository.UserRepository;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class ProfileService {
    private final UserRepository users;
    private final ResumeService resumeService;

    public ProfileService(UserRepository users, ResumeService resumeService) {
        this.users = users;
        this.resumeService = resumeService;
    }

    public ProfileResponse get(Long userId) {
        return ProfileResponse.from(findJobSeeker(userId));
    }

    @Transactional
    public ProfileResponse save(Long userId, ProfileRequest request) {
        User user = findJobSeeker(userId);
        if (request.name() != null && !request.name().isBlank()) {
            user.setName(request.name().trim());
        }
        user.setPhone(clean(request.phone()));
        user.setLocation(clean(request.location()));
        user.setSkills(clean(request.skills()));
        user.setEducation(clean(request.education()));
        user.setExperience(clean(request.experience()));
        return ProfileResponse.from(users.save(user));
    }

    @Transactional
    public ProfileResponse uploadResume(Long userId, MultipartFile file) {
        return ProfileResponse.from(resumeService.upload(findJobSeeker(userId), file));
    }

    public ResponseEntity<Resource> downloadOwnResume(Long userId) {
        return resumeService.downloadOwn(findJobSeeker(userId));
    }

    private User findJobSeeker(Long userId) {
        User user = users.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User account not found"));
        if (!"JOB_SEEKER".equals(user.getRole())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Job seeker access required");
        }
        return user;
    }

    private String clean(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
