package work.growindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import work.growindia.entity.WorkerProfile;

import java.util.Optional;
import java.util.UUID;

public interface WorkerProfileRepository
        extends JpaRepository<WorkerProfile, UUID> {

    Optional<WorkerProfile> findByUserAccountId(UUID userAccountId);
}
