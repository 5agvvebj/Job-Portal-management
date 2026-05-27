package com.example.jobportal.service;

import com.example.jobportal.dto.ApplicationRequestDTO;
import com.example.jobportal.dto.ApplicationResponseDTO;
import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.Student;
import com.example.jobportal.repository.ApplicationRepository;
import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private JobRepository jobRepository;

    public ResponseEntity<?> applyJob(ApplicationRequestDTO dto) {

        boolean alreadyApplied =
                applicationRepository.existsByStudentIdAndJobId(
                        dto.getStudentId(),
                        dto.getJobId()
                );

        if (alreadyApplied) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Student already applied to this job");
        }

        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Job job = jobRepository.findById(dto.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found"));

        Application application = new Application();

        application.setApplicationDate(LocalDate.now());
        application.setStatus("APPLIED");
        application.setStudent(student);
        application.setJob(job);

        Application saved = applicationRepository.save(application);

        ApplicationResponseDTO response =
                new ApplicationResponseDTO(
                        saved.getId(),
                        job.getCompanyName(),
                        job.getRole(),
                        student.getName(),
                        saved.getStatus()
                );

        return ResponseEntity.ok(response);
    }

    public List<ApplicationResponseDTO> getAllApplications() {

        return applicationRepository.findAll()
                .stream()
                .map(app -> new ApplicationResponseDTO(
                        app.getId(),
                        app.getJob().getCompanyName(),
                        app.getJob().getRole(),
                        app.getStudent().getName(),
                        app.getStatus()
                ))
                .collect(Collectors.toList());
    }
}