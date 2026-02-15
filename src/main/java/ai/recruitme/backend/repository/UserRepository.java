package ai.recruitme.backend.repository;

import ai.recruitme.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    // Custom query to find all HRs belonging to a specific company 🏢
    List<User> findByOrgId(UUID orgId);

    // Custom query to find a user by their unique login email 📧
    Optional<User> findByEmail(String email);

    List<User> findByOrgIdAndActiveTrue(UUID orgId);

    User findByEmailAndActiveTrue(String email);

}