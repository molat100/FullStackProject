package com.molat.jobtracker.repository;

import com.molat.jobtracker.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long>,
                JpaSpecificationExecutor<JobApplication> {

    List<JobApplication> findByCompanyContainingIgnoreCase(String company);

    List<JobApplication> findByStatusIgnoreCase(String status);

    List<JobApplication> findByCompanyIgnoreCaseAndStatusIgnoreCase(
            String company,
            String status
    );

    long countByStatusIgnoreCase(String status);
}