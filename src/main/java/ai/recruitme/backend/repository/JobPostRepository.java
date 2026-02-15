package ai.recruitme.backend.repository;

import ai.recruitme.backend.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost, UUID> {

    /**
     * Finds all job buckets for a specific organization.
     * Essential for multi-tenant isolation.
     */
    List<JobPost> findByOrgId(UUID orgId);
}