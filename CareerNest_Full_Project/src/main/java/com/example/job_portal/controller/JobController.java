package com.example.job_portal.controller;

import com.example.job_portal.dto.*;
import com.example.job_portal.service.JobService;
import com.example.job_portal.util.SessionUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    @GetMapping
    public List<JobResponse> all() {
        return service.all();
    }

    @GetMapping("/my-jobs")
    public List<JobResponse> mine(HttpServletRequest r) {
        SessionUtil.role(r, "RECRUITER");
        return service.mine(SessionUtil.userId(r));
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobResponse create(
        @Valid
        @RequestBody
        JobRequest body, HttpServletRequest r) {
        SessionUtil.role(r, "RECRUITER");
        return service.create(body, SessionUtil.userId(r));
    }

    @PutMapping("/{id}")
    public JobResponse update(
        @PathVariable
        Long id,
        @Valid
        @RequestBody
        JobRequest body, HttpServletRequest r) {
        SessionUtil.role(r, "RECRUITER");
        return service.update(id, body, SessionUtil.userId(r));
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
        @PathVariable
        Long id, HttpServletRequest r) {
        SessionUtil.role(r, "RECRUITER");
        service.delete(id, SessionUtil.userId(r));
    }
}
