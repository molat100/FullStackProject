package com.molat.jobtracker.repository;

import com.molat.jobtracker.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByCompanyContainingIgnoreCase(String company);
}