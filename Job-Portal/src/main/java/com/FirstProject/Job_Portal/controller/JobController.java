package com.FirstProject.Job_Portal.controller;

import com.FirstProject.Job_Portal.model.Application;
import com.FirstProject.Job_Portal.model.job;
import com.FirstProject.Job_Portal.repository.ApplicationRepository;
import com.FirstProject.Job_Portal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobRepository jobRepository;

    // GET all jobs
    @GetMapping
    public List<job> getAllJobs() {
        return jobRepository.findAll();
    }

    // POST create a job
    @PostMapping
    public job createJob(@RequestBody job job) {
        return jobRepository.save(job);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getJobById(@PathVariable Long id) {
        return jobRepository.findById(id)
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElse(ResponseEntity
                        .status(404)
                        .body("Job not found with id: " + id));
    }

    // DELETE a job by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteJob(@PathVariable Long id) {
        if (!jobRepository.existsById(id)) {
            return ResponseEntity.status(404).body("Job not found");
        }
        // Delete all applications for this job first
        List<Application> apps = applicationRepository.findByJobId(id);
        applicationRepository.deleteAll(apps);
        // Then delete the job
        jobRepository.deleteById(id);
        return ResponseEntity.ok("Job deleted successfully");
    }


}
