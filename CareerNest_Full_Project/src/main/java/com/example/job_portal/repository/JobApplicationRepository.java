package com.example.job_portal.repository;

import com.example.job_portal.entity.JobApplication;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    boolean existsByJob_IdAndApplicant_Id(Long jobId, Long applicantId);
    @EntityGraph(attributePaths = {
            "applicant", "job"
        }
    )
    List<JobApplication> findByApplicant_IdOrderByAppliedAtDesc(Long applicantId);
    @EntityGraph(attributePaths = {
            "applicant", "job"
        }
    )
    List<JobApplication> findByJob_Recruiter_IdOrderByAppliedAtDesc(Long recruiterId);
    long countByJob_Id(Long jobId);
    @EntityGraph(attributePaths = {
            "applicant", "job"
        }
    )
    Optional<JobApplication> findByIdAndJob_Recruiter_Id(Long id, Long recruiterId);
}
