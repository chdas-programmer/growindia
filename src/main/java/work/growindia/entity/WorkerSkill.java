package work.growindia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "worker_skills",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {
                        "worker_profile_id",
                        "problem_id",
                        "sub_category_id"
                })
        },
        indexes = {
                @Index(name = "idx_problem_id", columnList = "problem_id"),
                @Index(name = "idx_sub_category_id", columnList = "sub_category_id")
        }
)

@Getter
@Setter
public class WorkerSkill extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "worker_profile_id", nullable = false)
    private WorkerProfile workerProfile;

    // For Skill / Service Based
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id")
    private Problem problem;

    // For Daily Job
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_category_id")
    private SubCategory subCategory;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(precision = 10, scale = 2)
    private BigDecimal dailyRate;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(nullable = false)
    private Boolean verified = false;

}

