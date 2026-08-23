package com.molat.jobtracker.mapper;

import com.molat.jobtracker.dto.JobApplicationResponse;
import com.molat.jobtracker.model.JobApplication;

public class JobApplicationMapper {

    public static JobApplicationResponse toResponse(JobApplication job) {

        return new JobApplicationResponse(
                job.getId(),
                job.getCompany(),
                job.getPosition(),
                job.getCountry(),
                job.getStatus(),
                job.getNotes(),
                job.getJobLink(),
                job.getAppliedDate(),
                job.getSalary()
        );
    }
}