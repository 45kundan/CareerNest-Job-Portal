package com.example.job_portal.service;

import com.example.job_portal.dto.ApplicationResponse;
import com.example.job_portal.entity.ApplicationStatus;
import com.example.job_portal.entity.Job;
import com.example.job_portal.entity.JobApplication;
import com.example.job_portal.entity.User;
import com.example.job_portal.repository.JobApplicationRepository;
import com.example.job_portal.repository.JobRepository;
import com.example.job_portal.repository.UserRepository;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ApplicationService {
    private final JobApplicationRepository applications;
    private final JobRepository jobs;
    private final UserRepository users;

    public ApplicationService(JobApplicationRepository applications, JobRepository jobs, UserRepository users) {
        this.applications = applications;
        this.jobs = jobs;
        this.users = users;
    }

    @Transactional
    public ApplicationResponse apply(Long jobId, Long applicantId) {
        Job job = jobs.findById(jobId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
            "Job not found"));
        if (!"ACTIVE".equals(job.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This job is not accepting applications");
        }
        if (applications.existsByJob_IdAndApplicant_Id(jobId, applicantId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You have already applied to this job");
        }
        User applicant = users.findById(applicantId).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Please login again"));
        JobApplication application = new JobApplication();
        application.setJob(job);
        application.setApplicant(applicant);
        application.setStatus(ApplicationStatus.PENDING);
        try {
            return ApplicationResponse.from(applications.saveAndFlush(application));
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You have already applied to this job");
        }
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> mine(Long applicantId) {
        return applications.findByApplicant_IdOrderByAppliedAtDesc(applicantId).stream().map(ApplicationResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> recruiterApplicants(Long recruiterId) {
        return applications.findByJob_Recruiter_IdOrderByAppliedAtDesc(recruiterId).stream().map(ApplicationResponse::from).toList();
    }

    @Transactional
    public ApplicationResponse updateStatus(Long applicationId, Long recruiterId, ApplicationStatus status) {
        if (status != ApplicationStatus.SHORTLISTED && status != ApplicationStatus.ACCEPTED && status != ApplicationStatus.REJECTED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported application status");
        }
        JobApplication application = applications.findByIdAndJob_Recruiter_Id(applicationId,
            recruiterId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Application not found or access denied"));
        application.setStatus(status);
        return ApplicationResponse.from(applications.save(application));
    }
}
