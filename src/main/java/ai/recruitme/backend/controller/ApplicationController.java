package ai.recruitme.backend.controller;

import ai.recruitme.backend.model.JobPost;
import ai.recruitme.backend.repository.JobPostRepository;
import ai.recruitme.backend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/applications")
public class ApplicationController {

    private final JobPostRepository jobRepository;

    public ApplicationController(JobPostRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    /**
     * Candidate applies to a specific Job Bucket.
     * This makes them visible to the Lead HR of that Org.
     */
    @PostMapping("/apply")
    public ResponseEntity<String> applyToJob(@RequestParam UUID jobId, @RequestParam UUID candidateId) {
        // In a real flow, you'd save this to a 'shortlists' or 'applications' table
        // For now, we will log the intent which connects the Candidate to the Job's OrgID
        System.out.println("Candidate " + candidateId + " applied for Job " + jobId);

        return ResponseEntity.ok("Application submitted successfully!");
    }

    /**
     * Public endpoint to fetch all jobs for the Search Tab.
     */
    @GetMapping("/public/all")
    public ResponseEntity<?> getAllPublicJobs() {
        return ResponseEntity.ok(jobRepository.findAll());
    }
}