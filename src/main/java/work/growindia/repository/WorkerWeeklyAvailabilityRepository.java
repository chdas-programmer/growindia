package work.growindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import work.growindia.entity.WorkerWeeklyAvailability;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public interface WorkerWeeklyAvailabilityRepository
        extends JpaRepository<WorkerWeeklyAvailability, UUID> {

    List<WorkerWeeklyAvailability> findByWorkerProfileId(UUID workerProfileId);

    List<WorkerWeeklyAvailability> findByWorkerProfileIdAndDayOfWeek(
            UUID workerProfileId,
            DayOfWeek dayOfWeek
    );

    boolean existsByWorkerProfileIdAndDayOfWeekAndStartTimeAndEndTime(
            UUID workerProfileId,
            DayOfWeek dayOfWeek,
            LocalTime startTime,
            LocalTime endTime
    );
}
