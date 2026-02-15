package ai.recruitme.backend.controller;

import ai.recruitme.backend.model.User;
import ai.recruitme.backend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/hr")
public class HRManagementController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public HRManagementController(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Only Lead HR can access this
    @PreAuthorize("hasAuthority('LEAD_HR')")
    @PostMapping("/add")
    public ResponseEntity<User> addSubHR(@RequestBody User subHR, @RequestParam UUID orgId) {
        // 1. Set the Organization ID from the Lead HR's context
        subHR.setOrgId(orgId);

        // 2. Enforce the SUB_HR role programmatically
        subHR.setRole(User.Role.SUB_HR);

        // 3. Encrypt the password provided by the Lead HR before storing
        subHR.setPassword(passwordEncoder.encode(subHR.getPassword()));

        // 4. Ensure the account is active immediately
        subHR.setActive(true);

        User savedUser = userRepository.save(subHR);

        // Clear the password from the response object for security
        savedUser.setPassword(null);

        return ResponseEntity.ok(savedUser);
    }

    @PreAuthorize("hasAuthority('LEAD_HR')")
    @GetMapping("/team")
    public ResponseEntity<List<User>> getTeam(@RequestParam UUID orgId) {
        return ResponseEntity.ok(userRepository.findByOrgId(orgId));
    }

    // ... existing add and get methods ...

    /**
     * Update a Sub-HR's details (Name or Active status)
     *
     */
    @PreAuthorize("hasAuthority('LEAD_HR')")
    @PutMapping("/update/{id}")
    public ResponseEntity<User> updateSubHR(@PathVariable UUID id, @RequestBody User details) {
        User hr = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("HR Member not found"));

        hr.setName(details.getName());
        // Lead HR can deactivate a Sub-HR to revoke access immediately
        hr.setActive(details.isActive());

        return ResponseEntity.ok(userRepository.save(hr));
    }

    /**
     * Remove a Sub-HR from the organization completely
     *
     */
    @PreAuthorize("hasAuthority('LEAD_HR')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteSubHR(@PathVariable UUID id) {
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}