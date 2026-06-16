package work.growindia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(
        name = "worker_blocked_dates",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "worker_profile_id",
                                "blocked_date"
                        }
                )
        }
)
@Getter
@Setter
public class WorkerBlockedDate extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_profile_id", nullable = false)
    private WorkerProfile workerProfile;

    @Column(name = "blocked_date", nullable = false)
    private LocalDate blockedDate;
}
