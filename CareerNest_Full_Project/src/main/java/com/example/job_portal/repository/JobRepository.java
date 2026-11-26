package com.example.job_portal.repository;

import com.example.job_portal.entity.Job;
import java.util.*;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    @EntityGraph(attributePaths = {
            "recruiter"
        }
    )
    List<Job> findByStatusOrderByIdDesc(String status);
    @EntityGraph(attributePaths = {
            "recruiter"
        }
    )
    List<Job> findByRecruiter_IdOrderByIdDesc(Long recruiterId);
    @EntityGraph(attributePaths = {
            "recruiter"
        }
    )
    Optional<Job> findByIdAndRecruiter_Id(Long id, Long recruiterId);
}
