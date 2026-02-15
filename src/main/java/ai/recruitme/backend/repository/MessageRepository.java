package ai.recruitme.backend.repository;

import ai.recruitme.backend.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {
    // Find all messages for a specific applicant in a specific organization
    List<Message> findByOrgIdAndReceiverIdOrderBySentAtAsc(UUID orgId, UUID receiverId);

    // Find messages sent by a specific Lead or Sub HR
    List<Message> findBySenderId(UUID senderId);

    List<Message> findByOrgIdOrderBySentAtDesc(UUID orgId);

}