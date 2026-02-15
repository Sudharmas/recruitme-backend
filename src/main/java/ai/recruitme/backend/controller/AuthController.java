package ai.recruitme.backend.controller;

import ai.recruitme.backend.config.JwtService;
import ai.recruitme.backend.dto.AuthResponse;
import ai.recruitme.backend.dto.LoginRequest;
import ai.recruitme.backend.model.User;
import ai.recruitme.backend.repository.UserRepository;
import ai.recruitme.backend.service.AuthService;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import javax.management.remote.JMXAuthenticator;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager; // Now resolved
    private final JwtService jwtService;
    private AuthService authService;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService, AuthService authService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.authService = authService;
    }

    @PostMapping("/register-candidate")
    public ResponseEntity<String> registerCandidate(@RequestBody User candidate) {
        // FIX: userRepository.findByEmail returns Optional<User>
        Optional<User> existingUser = userRepository.findByEmail(candidate.getEmail());

        if (existingUser.isPresent()) {
            return ResponseEntity.badRequest().body("Email already registered!");
        }

        // FIX: Reference the enum via User.Role
        candidate.setRole(User.Role.CANDIDATE);
        candidate.setPassword(passwordEncoder.encode(candidate.getPassword()));

        userRepository.save(candidate);

        return ResponseEntity.ok("Candidate profile created and stored successfully!");
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // This line checks the email AND the BCrypt password hash
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            // Generate the token for the frontend to store
            String token = jwtService.generateToken(authentication);

            return ResponseEntity.ok(new AuthResponse(token));
        } catch (AuthenticationException e) {
            // If it fails here, the password or email is definitely wrong in the DB
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
    }

    @PostMapping("/login/hr")
    public ResponseEntity<?> loginHR(@RequestBody LoginRequest request) {
        try {
            // Pass "HR" as the required portal type
            AuthResponse response = authService.authenticate(request, "HR");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @PostMapping("/login/candidate")
    public ResponseEntity<?> loginCandidate(@RequestBody LoginRequest request) {
        try {
            // Pass "CANDIDATE" as the required portal type
            AuthResponse response = authService.authenticate(request, "CANDIDATE");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}