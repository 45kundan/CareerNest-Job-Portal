package com.example.job_portal.service;

import com.example.job_portal.dto.*;
import com.example.job_portal.entity.*;
import com.example.job_portal.repository.*;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class JobService {
    private final JobRepository jobs;
    private final UserRepository users;
    private final JobApplicationRepository applications;

    public JobService(JobRepository jobs, UserRepository users, JobApplicationRepository applications) {
        this.jobs = jobs;
        this.users = users;
        this.applications = applications;
    }

    public List<JobResponse> all() {
        return jobs.findByStatusOrderByIdDesc("ACTIVE").stream().map(JobResponse::from).toList();
    }

    public List<JobResponse> mine(Long recruiterId) {
        return jobs.findByRecruiter_IdOrderByIdDesc(recruiterId).stream().map(JobResponse::from).toList();
    }

    @Transactional
    public JobResponse create(JobRequest r, Long recruiterId) {
        User u = users.findById(recruiterId).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        Job j = new Job();
        apply(j, r);
        j.setRecruiter(u);
        j.setStatus("ACTIVE");
        return JobResponse.from(jobs.save(j));
    }

    @Transactional
    public JobResponse update(Long id, JobRequest r, Long recruiterId) {
        Job j = owned(id, recruiterId);
        apply(j, r);
        return JobResponse.from(jobs.save(j));
    }

    @Transactional
    public void delete(Long id, Long recruiterId) {
        Job j = owned(id, recruiterId);
        if (applications.countByJob_Id(id)>0) throw new ResponseStatusException(HttpStatus.CONFLICT,
            "This job has applications. Close it instead of deleting it.");
        jobs.delete(j);
    }

    private Job owned(Long id, Long recruiterId) {
        return jobs.findByIdAndRecruiter_Id(id,
            recruiterId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Job not found or access denied"));
    }

    private void apply(Job j, JobRequest r) {
        j.setTitle(r.title().trim());
        j.setCompanyName(r.companyName().trim());
        j.setLocation(r.location().trim());
        j.setSalary(r.salary());
        j.setDescription(r.description().trim());
    }
}
