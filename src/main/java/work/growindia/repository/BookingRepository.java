package work.growindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import work.growindia.entity.Booking;
import work.growindia.entity.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {

    List<Booking> findByWorkerId(UUID workerId);

    @Query("""
        SELECT b FROM Booking b
        WHERE b.worker.id = :workerId
        AND b.status IN ('ACCEPTED','IN_PROGRESS')
        AND b.actualEndTime IS NULL
        """)
    List<Booking> findActiveBookings(UUID workerId);

}
