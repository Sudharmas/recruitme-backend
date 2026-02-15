package ai.recruitme.backend.service;

import ai.recruitme.backend.dto.AuthResponse;
import ai.recruitme.backend.dto.LoginRequest;
import ai.recruitme.backend.dto.SignupRequest;
import ai.recruitme.backend.model.Organization;
import ai.recruitme.backend.model.User;
import ai.recruitme.backend.repository.OrganizationRepository;
import ai.recruitme.backend.repository.UserRepository;
import ai.recruitme.backend.util.JwtUtil;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final OrganizationRepository orgRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       OrganizationRepository orgRepository,
                       JwtUtil jwtUtil,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.orgRepository = orgRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerOrganizationAndLead(SignupRequest req) {
        Organization org = new Organization();
        org.setName(req.getOrgName());
        org.setLeadEmail(req.getEmail());
        org = orgRepository.save(org);

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setOrgId(org.getId());
        user.setRole(User.Role.LEAD_HR);
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        userRepository.save(user);
    }

    // ai/recruitme/backend/service/AuthService.java

    public AuthResponse authenticate(LoginRequest req, String portalType) {
        // 1. Find user by email
        User user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        // 2. Validate Password
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        // 3. ROLE GUARD: Check if user matches the portal they are trying to access 🛡️
        if ("HR".equalsIgnoreCase(portalType)) {
            if (user.getRole() == User.Role.CANDIDATE) {
                throw new RuntimeException("Access Denied: Use the Candidate Portal to log in.");
            }
        } else if ("CANDIDATE".equalsIgnoreCase(portalType)) {
            if (user.getRole() != User.Role.CANDIDATE) {
                throw new RuntimeException("Access Denied: Use the HR Enterprise Portal to log in.");
            }
        }

        // 4. Generate Token (Using your existing JwtUtil)
        String token = jwtUtil.generateToken(user.getId(), user.getOrgId(), user.getRole().name());

        return new AuthResponse(token);
    }
}