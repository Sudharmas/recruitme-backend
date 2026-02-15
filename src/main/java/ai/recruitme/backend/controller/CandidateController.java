package ai.recruitme.backend.controller;

import ai.recruitme.backend.model.Candidate;
import ai.recruitme.backend.model.User;
import ai.recruitme.backend.repository.UserRepository;
import ai.recruitme.backend.service.CandidateService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lake")
public class CandidateController {

    private final CandidateService candidateService;
    private UserRepository userRepository;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping("/add")
    public ResponseEntity<Candidate> addCandidate(@RequestBody Candidate candidate, @RequestParam UUID orgId) {
        return ResponseEntity.ok(candidateService.addCandidate(candidate, orgId));
    }

    @GetMapping("/candidates")
    public ResponseEntity<List<Candidate>> getLake(@RequestParam UUID orgId) {
        return ResponseEntity.ok(candidateService.getLakeByOrg(orgId));
    }

    @PutMapping("/update-resume")
    public ResponseEntity<String> updateResume(@RequestBody Map<String, String> payload, @AuthenticationPrincipal User user) {
        user.setResumeUrl(payload.get("resumeUrl"));

        userRepository.save(user);
        return ResponseEntity.ok("Resume URL updated in database");
    }
}