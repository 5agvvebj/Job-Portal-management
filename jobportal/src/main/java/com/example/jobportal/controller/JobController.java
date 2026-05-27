package com.example.jobportal.controller;

import com.example.jobportal.dto.JobDTO;
import com.example.jobportal.entity.Job;
import com.example.jobportal.service.JobService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public ResponseEntity<Job> createJob(
            @RequestBody JobDTO dto
    ) {

        return ResponseEntity.ok(
                jobService.createJob(dto)
        );
    }

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {

        return ResponseEntity.ok(
                jobService.getAllJobs()
        );
    }
}