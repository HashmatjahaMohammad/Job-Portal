package com.FirstProject.Job_Portal.controller;

import com.FirstProject.Job_Portal.model.Application;
import com.FirstProject.Job_Portal.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.FirstProject.Job_Portal.repository.UserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    // Seeker applies to a job
    @PostMapping("/{jobId}/{seekerId}")
    public ResponseEntity<Object> apply(
            @PathVariable Long jobId,
            @PathVariable Long seekerId) {

        if (applicationRepository.existsByJobIdAndSeekerId(jobId, seekerId)) {
            return ResponseEntity.status(400).body("Already applied to this job");
        }

        Application app = new Application();
        app.setJobId(jobId);
        app.setSeekerId(seekerId);
        app.setStatus("PENDING");
        app.setAppliedDate(LocalDate.now());

        return ResponseEntity.status(201).body(applicationRepository.save(app));
    }

    // Seeker sees their applications
    @GetMapping("/my/{seekerId}")
    public List<Application> getMyApplications(@PathVariable Long seekerId) {
        return applicationRepository.findBySeekerId(seekerId);
    }

    // Employer sees applicants for a job
    @GetMapping("/job/{jobId}")
    public List<Application> getApplicants(@PathVariable Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }

    // Employer accepts or rejects
    @PutMapping("/{id}/status")
    public ResponseEntity<Object> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return applicationRepository.findById(id)
                .map(app -> {
                    app.setStatus(status);
                    return ResponseEntity.ok((Object) applicationRepository.save(app));
                })
                .orElse(ResponseEntity.status(404).body("Application not found"));
    }

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/job/{jobId}/details")
    public ResponseEntity<Object> getApplicantsWithDetails(@PathVariable Long jobId) {
        List<Application> applications = applicationRepository.findByJobId(jobId);

        List<Map<String, Object>> result = new ArrayList<>();
        for (Application app : applications) {
            userRepository.findById(app.getSeekerId()).ifPresent(user -> {
                Map<String, Object> entry = new HashMap<>();
                entry.put("applicationId", app.getId());
                entry.put("status", app.getStatus());
                entry.put("appliedDate", app.getAppliedDate());
                entry.put("seekerName", user.getName());
                entry.put("seekerEmail", user.getEmail());
                result.add(entry);
            });
        }
        return ResponseEntity.ok(result);
    }
}
