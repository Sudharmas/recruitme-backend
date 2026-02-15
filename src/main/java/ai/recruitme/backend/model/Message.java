package ai.recruitme.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "messages")
@Data
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "org_id", nullable = false)
    private UUID orgId;

    @Column(name = "sender_id", nullable = false)
    private UUID senderId; // The specific HR (Lead or Sub)

    @Column(name = "receiver_id", nullable = false)
    private UUID receiverId; // The Applicant ID

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(name = "sent_at")
    private LocalDateTime sentAt = LocalDateTime.now();

    @Column(name = "lead_email_used")
    private String leadEmailUsed; // Captured from Organization at time of sending
}