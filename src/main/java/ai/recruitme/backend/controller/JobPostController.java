package ai.recruitme.backend.controller;

import ai.recruitme.backend.model.JobPost;
import ai.recruitme.backend.repository.JobPostRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobPostController {

    private final JobPostRepository jobPostRepository;

    public JobPostController(JobPostRepository jobPostRepository) {
        this.jobPostRepository = jobPostRepository;
    }

    @PostMapping("/create")
    public ResponseEntity<JobPost> createJob(@RequestBody JobPost jobPost, @RequestParam UUID orgId) {
        jobPost.setOrgId(orgId);
        return ResponseEntity.ok(jobPostRepository.save(jobPost));
    }

    @GetMapping("/all")
    public ResponseEntity<List<JobPost>> getJobs(@RequestParam UUID orgId) {
        return ResponseEntity.ok(jobPostRepository.findByOrgId(orgId));
    }
}