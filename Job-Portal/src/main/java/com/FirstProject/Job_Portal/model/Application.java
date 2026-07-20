package com.FirstProject.Job_Portal.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long jobId;
    private Long seekerId;
    private String status; // PENDING, ACCEPTED, REJECTED
    private LocalDate appliedDate;

    public Long getId() { return id; }
    public Long getJobId() { return jobId; }
    public Long getSeekerId() { return seekerId; }
    public String getStatus() { return status; }
    public LocalDate getAppliedDate() { return appliedDate; }

    public void setId(Long id) { this.id = id; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public void setSeekerId(Long seekerId) { this.seekerId = seekerId; }
    public void setStatus(String status) { this.status = status; }
    public void setAppliedDate(LocalDate appliedDate) { this.appliedDate = appliedDate; }
}
