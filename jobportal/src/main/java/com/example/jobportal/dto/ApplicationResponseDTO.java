package com.example.jobportal.dto;

public class ApplicationResponseDTO {

    private Long applicationId;
    private String companyName;
    private String role;
    private String studentName;
    private String status;

    public ApplicationResponseDTO() {
    }

    public ApplicationResponseDTO(Long applicationId,
                                  String companyName,
                                  String role,
                                  String studentName,
                                  String status) {

        this.applicationId = applicationId;
        this.companyName = companyName;
        this.role = role;
        this.studentName = studentName;
        this.status = status;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}