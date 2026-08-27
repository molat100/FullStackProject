package com.molat.jobtracker.service;

import com.molat.jobtracker.dto.JobApplicationResponse;
import com.molat.jobtracker.exception.JobApplicationNotFoundException;
import com.molat.jobtracker.mapper.JobApplicationMapper;
import com.molat.jobtracker.model.JobApplication;
import com.molat.jobtracker.repository.JobApplicationRepository;
import com.molat.jobtracker.specification.JobApplicationSpecification;
import com.molat.jobtracker.dto.JobStatisticsResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public List<JobApplicationResponse> getAllJobs() {

        return repository.findAll()
                .stream()
                .map(JobApplicationMapper::toResponse)
                .toList();
    }

    public JobApplicationResponse saveJob(JobApplication job) {

        JobApplication savedJob = repository.save(job);

        return JobApplicationMapper.toResponse(savedJob);
    }

    public JobApplicationResponse updateJob(
            Long id,
            JobApplication updatedJob) {

        JobApplication existingJob = repository.findById(id)
                .orElseThrow(() -> new JobApplicationNotFoundException(id));

        existingJob.setCompany(updatedJob.getCompany());
        existingJob.setPosition(updatedJob.getPosition());
        existingJob.setCountry(updatedJob.getCountry());
        existingJob.setStatus(updatedJob.getStatus());
        existingJob.setNotes(updatedJob.getNotes());
        existingJob.setJobLink(updatedJob.getJobLink());
        existingJob.setAppliedDate(updatedJob.getAppliedDate());
        existingJob.setSalary(updatedJob.getSalary());

        JobApplication savedJob = repository.save(existingJob);

        return JobApplicationMapper.toResponse(savedJob);
    }

    public void deleteJob(Long id) {

        JobApplication job = repository.findById(id)
                .orElseThrow(() -> new JobApplicationNotFoundException(id));

        repository.delete(job);
    }

    public List<JobApplicationResponse> searchByCompany(String company) {

        return repository.findByCompanyContainingIgnoreCase(company)
                .stream()
                .map(JobApplicationMapper::toResponse)
                .toList();
    }

    public List<JobApplicationResponse> filterByStatus(String status) {

        return repository.findByStatusIgnoreCase(status)
                .stream()
                .map(JobApplicationMapper::toResponse)
                .toList();
    }

    public List<JobApplicationResponse> filterByCompanyAndStatus(
            String company,
            String status) {

        return repository
                .findByCompanyIgnoreCaseAndStatusIgnoreCase(company, status)
                .stream()
                .map(JobApplicationMapper::toResponse)
                .toList();
    }

    public List<JobApplicationResponse> getJobsSorted(
            String field,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(field).descending()
                : Sort.by(field).ascending();

        return repository.findAll(sort)
                .stream()
                .map(JobApplicationMapper::toResponse)
                .toList();
    }

    public Page<JobApplicationResponse> getJobsPage(
            int page,
            int size) {

        return repository.findAll(
                PageRequest.of(page, size)
        ).map(JobApplicationMapper::toResponse);
    }

    public Page<JobApplicationResponse> searchJobs(
            String company,
            String status,
            String country,
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(
                page,
                size,
                sort
        );

        Specification<JobApplication> specification =
                JobApplicationSpecification.hasCompany(company)
                        .and(JobApplicationSpecification.hasStatus(status))
                        .and(JobApplicationSpecification.hasCountry(country));

        return repository.findAll(specification, pageable)
                .map(JobApplicationMapper::toResponse);
    }
    public JobStatisticsResponse getStatistics() {

    long total = repository.count();

    long applied = repository.countByStatusIgnoreCase("Applied");
    long interview = repository.countByStatusIgnoreCase("Interview");
    long rejected = repository.countByStatusIgnoreCase("Rejected");
    long offer = repository.countByStatusIgnoreCase("Offer");

    return new JobStatisticsResponse(
            total,
            applied,
            interview,
            rejected,
            offer
    );
}
}