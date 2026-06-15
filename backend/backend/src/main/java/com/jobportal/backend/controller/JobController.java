package com.jobportal.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobportal.backend.entity.Job;
import com.jobportal.backend.repository.JobRepository;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin("*")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    // CREATE JOB
    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    // GET ALL JOBS
    @GetMapping
    public List<Job> getAllJobs(@RequestParam(required = false) String search,
                                @RequestParam(required = false) String skills,
                                @RequestParam(required = false) String interests,
                                @RequestParam(required = false) String location) {

        return jobRepository.findAll()
                .stream()
                .filter(job -> matches(job, search, skills, interests, location))
                .toList();
    }

    // GET JOB DETAILS
    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
        return jobRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // RECRUITER ACCESS
    @GetMapping("/recruiter")
    public String recruiterAccess() {

        return "Recruiter Access Only";
    }

    // UPDATE JOB
    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id,
                         @RequestBody Job updatedJob) {

        Job job = jobRepository.findById(id).orElseThrow();

        job.setTitle(updatedJob.getTitle());
        job.setDescription(updatedJob.getDescription());
        job.setCompany(updatedJob.getCompany());
        job.setLocation(updatedJob.getLocation());
        job.setJobType(updatedJob.getJobType());
        job.setSalaryRange(updatedJob.getSalaryRange());
        job.setSkills(updatedJob.getSkills());
        job.setInterests(updatedJob.getInterests());
        job.setResponsibilities(updatedJob.getResponsibilities());
        job.setRequirements(updatedJob.getRequirements());
        job.setPostedDate(updatedJob.getPostedDate());

        return jobRepository.save(job);
    }

    // DELETE JOB
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {

        jobRepository.deleteById(id);

        return "Job Deleted Successfully";
    }

    private boolean matches(Job job, String search, String skills, String interests, String location) {
        return containsAny(search, job.getTitle(), job.getCompany(), job.getDescription(), job.getSkills(), job.getInterests())
                && containsAllTokens(skills, job.getSkills())
                && containsAllTokens(interests, job.getInterests())
                && containsAny(location, job.getLocation());
    }

    private boolean containsAny(String value, String... fields) {
        if (value == null || value.isBlank()) {
            return true;
        }

        String needle = value.toLowerCase();

        for (String field : fields) {
            if (field != null && field.toLowerCase().contains(needle)) {
                return true;
            }
        }

        return false;
    }

    private boolean containsAllTokens(String value, String field) {
        if (value == null || value.isBlank()) {
            return true;
        }

        if (field == null || field.isBlank()) {
            return false;
        }

        String haystack = field.toLowerCase();
        String[] tokens = value.toLowerCase().split(",");

        for (String token : tokens) {
            String trimmed = token.trim();
            if (!trimmed.isEmpty() && !haystack.contains(trimmed)) {
                return false;
            }
        }

        return true;
    }
}
