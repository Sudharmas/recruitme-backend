package ai.recruitme.backend.repository;

import ai.recruitme.backend.model.Shortlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ShortlistRepository extends JpaRepository<Shortlist, UUID> {
    // Basic CRUD operations for shortlisting
}