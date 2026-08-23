package com.molat.jobtracker.dto;

public class JobApplicationResponse {

    private Long id;
    private String company;
    private String position;
    private String country;
    private String status;
    private String notes;
    private String jobLink;
    private String appliedDate;
    private Double salary;

    public JobApplicationResponse() {
    }

    public JobApplicationResponse(
            Long id,
            String company,
            String position,
            String country,
            String status,
            String notes,
            String jobLink,
            String appliedDate,
            Double salary) {

        this.id = id;
        this.company = company;
        this.position = position;
        this.country = country;
        this.status = status;
        this.notes = notes;
        this.jobLink = jobLink;
        this.appliedDate = appliedDate;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public String getCountry() {
        return country;
    }

    public String getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }

    public String getJobLink() {
        return jobLink;
    }

    public String getAppliedDate() {
        return appliedDate;
    }

    public Double getSalary() {
        return salary;
    }
}