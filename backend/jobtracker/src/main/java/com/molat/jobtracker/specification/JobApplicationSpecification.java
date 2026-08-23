package com.molat.jobtracker.specification;

import com.molat.jobtracker.model.JobApplication;
import org.springframework.data.jpa.domain.Specification;

public class JobApplicationSpecification {

    public static Specification<JobApplication> hasCompany(String company) {
        return (root, query, criteriaBuilder) -> {

            if (company == null || company.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("company")),
                    "%" + company.toLowerCase() + "%"
            );
        };
    }

    public static Specification<JobApplication> hasStatus(String status) {
        return (root, query, criteriaBuilder) -> {

            if (status == null || status.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    criteriaBuilder.lower(root.get("status")),
                    status.toLowerCase()
            );
        };
    }

    public static Specification<JobApplication> hasCountry(String country) {
        return (root, query, criteriaBuilder) -> {

            if (country == null || country.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    criteriaBuilder.lower(root.get("country")),
                    country.toLowerCase()
            );
        };
    }
}