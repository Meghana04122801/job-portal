package com.jobportal.backend.controller;

import java.util.List;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobportal.backend.entity.Application;
import com.jobportal.backend.repository.ApplicationRepository;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin("*")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    // APPLY JOB
    @PostMapping
    public Application applyJob(
            @RequestBody Application application) {

        if (application.getStatus() == null || application.getStatus().isBlank()) {
            application.setStatus("APPLIED");
        }

        application.setAppliedAt(LocalDateTime.now());

        return applicationRepository.save(application);
    }

    // GET ALL APPLICATIONS
    @GetMapping
    public List<Application> getApplications() {

        return applicationRepository.findAll();
    }

    // TRACK APPLICATION STATUS BY EMAIL
    @GetMapping("/track")
    public List<Application> trackApplications(@RequestParam String email) {

        return applicationRepository.findByApplicantEmailIgnoreCase(email);
    }

    // VIEW APPLICATION DETAILS
    @GetMapping("/{id}")
    public ResponseEntity<Application> getApplicationById(@PathVariable Long id) {

        return applicationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE APPLICATION STATUS
    @PutMapping("/{id}/status")
    public ResponseEntity<Application> updateStatus(@PathVariable Long id,
                                                    @RequestBody Application statusUpdate) {

        return applicationRepository.findById(id)
                .map(application -> {
                    application.setStatus(statusUpdate.getStatus());
                    return ResponseEntity.ok(applicationRepository.save(application));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
