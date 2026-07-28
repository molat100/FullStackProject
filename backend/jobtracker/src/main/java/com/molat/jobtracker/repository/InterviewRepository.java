package com.molat.jobtracker.repository;

import com.molat.jobtracker.model.Interview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewRepository
        extends JpaRepository<Interview, Long> {
}