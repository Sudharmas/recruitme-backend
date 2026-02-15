package ai.recruitme.backend.controller;

import ai.recruitme.backend.model.Message;
import ai.recruitme.backend.repository.MessageRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/activity")
public class AdminActivityController {

    private final MessageRepository messageRepository;

    public AdminActivityController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    /**
     * Allows Lead HR to see ALL messages sent by any team member.
     * This fulfills the 'Audit Trail' requirement for HR Management.
     */
    @PreAuthorize("hasAuthority('LEAD_HR')")
    @GetMapping("/logs")
    public ResponseEntity<List<Message>> getActivityLogs(@RequestParam UUID orgId) {
        // Fetches every message logged in the msg-DB for this organization
        return ResponseEntity.ok(messageRepository.findByOrgIdOrderBySentAtDesc(orgId));
    }
}