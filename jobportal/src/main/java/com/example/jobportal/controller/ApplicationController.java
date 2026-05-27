package com.example.jobportal.controller;

import com.example.jobportal.dto.ApplicationRequestDTO;
import com.example.jobportal.dto.ApplicationResponseDTO;
import com.example.jobportal.service.ApplicationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/apply")
    public ResponseEntity<?> applyJob(
            @RequestBody ApplicationRequestDTO dto
    ) {

        return applicationService.applyJob(dto);
    }

    @GetMapping
    public ResponseEntity<List<ApplicationResponseDTO>> getApplications() {

        return ResponseEntity.ok(
                applicationService.getAllApplications()
        );
    }
}