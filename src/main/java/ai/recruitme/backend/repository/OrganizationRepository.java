package ai.recruitme.backend.repository;

import ai.recruitme.backend.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, UUID> {
    // Standard database operations are now available! 🚀
    Optional<Organization> findByLeadEmail(String leadEmail);
}