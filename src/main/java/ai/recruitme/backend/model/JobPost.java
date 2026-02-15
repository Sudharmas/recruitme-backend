package ai.recruitme.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;
import java.util.List;
import java.time.LocalDateTime;

@Entity
@Table(name = "job_posts")
@Data
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String role; // e.g., Software Engineer, Product Manager

    @Column(name = "experience_required")
    private Integer experienceRequired; // in years

    @ElementCollection
    @CollectionTable(name = "job_required_skills", joinColumns = @JoinColumn(name = "job_id"))
    @Column(name = "skill")
    private List<String> requiredSkills; // Specific skills for the AI to match

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "org_id", nullable = false)
    private UUID orgId;

    private String status = "OPEN";

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}