package com.example.jobportal.service;

import com.example.jobportal.dto.JobDTO;
import com.example.jobportal.entity.Job;
import com.example.jobportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public Job createJob(JobDTO dto) {

        Job job = new Job();

        job.setCompanyName(dto.getCompanyName());
        job.setRole(dto.getRole());
        job.setPackageAmount(dto.getPackageAmount());
        job.setLocation(dto.getLocation());

        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
}