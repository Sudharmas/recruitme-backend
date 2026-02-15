package ai.recruitme.backend.service;

import ai.recruitme.backend.model.User;
import ai.recruitme.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public void deactivateUser(UUID adminId, UUID targetUserId) {
        // 1. Find the person doing the deactivating
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        // 2. Rule: Only LEAD_HR can deactivate users
        if (admin.getRole() != User.Role.LEAD_HR) {
            throw new RuntimeException("Access Denied: Only Lead HR can deactivate staff.");
        }

        // 3. Find the person being deactivated
        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new RuntimeException("User to deactivate not found"));

        // 4. Rule: Lead HR cannot deactivate themselves (prevents lock-outs)
        if (adminId.equals(targetUserId)) {
            throw new RuntimeException("Safety Lock: Lead HR cannot deactivate their own account.");
        }

        // 5. Perform Soft Delete
        targetUser.setActive(false);
        userRepository.save(targetUser);
    }
}