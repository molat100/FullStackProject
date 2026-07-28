package com.molat.jobtracker.controller;

import com.molat.jobtracker.model.JobApplication;
import com.molat.jobtracker.service.JobApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @GetMapping
    public List<JobApplication> getAllJobs() {
        return service.getAllJobs();
    }

    @GetMapping("/search")
    public List<JobApplication> searchJobs(@RequestParam String company) {
        return service.searchByCompany(company);
    }

    @PostMapping
    public JobApplication createJob(@RequestBody JobApplication job) {
        return service.saveJob(job);
    }

    @PutMapping("/{id}")
    public JobApplication updateJob(
            @PathVariable Long id,
            @RequestBody JobApplication job) {

        return service.updateJob(id, job);
    }

    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        service.deleteJob(id);
    }
}