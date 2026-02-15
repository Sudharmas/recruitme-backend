package ai.recruitme.backend.controller;

import ai.recruitme.backend.model.Message;
import ai.recruitme.backend.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    // Fixed: Updated to match connectAndShortlist in Service
    @PostMapping("/connect")
    public ResponseEntity<Message> connectCandidate(
            @RequestParam UUID senderId,
            @RequestParam UUID receiverId,
            @RequestParam UUID jobId,
            @RequestBody String content) {

        return ResponseEntity.ok(messageService.connectAndShortlist(senderId, receiverId, jobId, content));
    }

    // Fixed: Updated to match getMessagesByOrg in Service
    @GetMapping("/inbox")
    public ResponseEntity<List<Message>> getInbox(@RequestParam UUID orgId) {
        return ResponseEntity.ok(messageService.getMessagesByOrg(orgId));
    }
}