package work.growindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import work.growindia.entity.WorkerBlockedDate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WorkerBlockedDateRepository
        extends JpaRepository<WorkerBlockedDate, UUID> {

    List<WorkerBlockedDate> findByWorkerProfileId(UUID workerProfileId);

    boolean existsByWorkerProfileIdAndBlockedDate(
            UUID workerProfileId,
            LocalDate blockedDate
    );

    Optional<WorkerBlockedDate> findByWorkerProfileIdAndBlockedDate(
            UUID workerProfileId,
            LocalDate blockedDate
    );
}
