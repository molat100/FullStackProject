package com.molat.jobtracker.controller;

import com.molat.jobtracker.model.Interview;
import com.molat.jobtracker.service.InterviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    private final InterviewService service;

    public InterviewController(InterviewService service) {
        this.service = service;
    }

    @GetMapping
    public List<Interview> getAllInterviews() {
        return service.getAllInterviews();
    }

    @PostMapping
    public Interview createInterview(@RequestBody Interview interview) {
        return service.saveInterview(interview);
    }
}