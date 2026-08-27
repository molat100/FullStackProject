package com.molat.jobtracker.dto;

public record JobStatisticsResponse(
        long total,
        long applied,
        long interview,
        long rejected,
        long offer
) {
}