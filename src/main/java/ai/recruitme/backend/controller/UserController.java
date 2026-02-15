package ai.recruitme.backend.controller;

import ai.recruitme.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Endpoint for Lead HR to deactivate a Sub HR.
     * In a production environment with Auth, 'adminId' would be pulled
     * from the security context (JWT/Session).
     */
    @PatchMapping("/{targetUserId}/deactivate")
    public ResponseEntity<String> deactivateUser(
            @RequestParam UUID adminId,
            @PathVariable UUID targetUserId) {

        try {
            userService.deactivateUser(adminId, targetUserId);
            return ResponseEntity.ok("User has been successfully deactivated.");
        } catch (RuntimeException e) {
            // Returns the specific error message (e.g., "Access Denied")
            // so the frontend can show it to the user.
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }
}