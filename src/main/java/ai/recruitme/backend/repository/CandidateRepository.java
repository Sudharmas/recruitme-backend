package ai.recruitme.backend.repository;

import ai.recruitme.backend.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, UUID> {
    // Crucial for enterprise: only show candidates belonging to the HR's company
    List<Candidate> findByOrgId(UUID orgId);
}