package com.molat.jobtracker.service;

import com.molat.jobtracker.model.JobApplication;
import com.molat.jobtracker.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public List<JobApplication> getAllJobs() {
        return repository.findAll();
    }

    public JobApplication saveJob(JobApplication job) {
        return repository.save(job);
    }

    public JobApplication updateJob(Long id, JobApplication updatedJob) {
        JobApplication existingJob = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job application not found"));

        existingJob.setCompany(updatedJob.getCompany());
        existingJob.setPosition(updatedJob.getPosition());
        existingJob.setCountry(updatedJob.getCountry());
        existingJob.setStatus(updatedJob.getStatus());
        existingJob.setNotes(updatedJob.getNotes());
        existingJob.setJobLink(updatedJob.getJobLink());
        existingJob.setAppliedDate(updatedJob.getAppliedDate());
        existingJob.setSalary(updatedJob.getSalary());

        return repository.save(existingJob);
    }

    public void deleteJob(Long id) {
        repository.deleteById(id);
    }

    public List<JobApplication> searchByCompany(String company) {
        return repository.findByCompanyContainingIgnoreCase(company);
    }
}