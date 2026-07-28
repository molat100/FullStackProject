package com.molat.jobtracker.service;

import com.molat.jobtracker.model.Interview;
import com.molat.jobtracker.repository.InterviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewService {

    private final InterviewRepository repository;

    public InterviewService(InterviewRepository repository) {
        this.repository = repository;
    }

    public List<Interview> getAllInterviews() {
        return repository.findAll();
    }

    public Interview saveInterview(Interview interview) {
        return repository.save(interview);
    }
}