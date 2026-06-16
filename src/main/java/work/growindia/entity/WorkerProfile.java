package work.growindia.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import work.growindia.entity.BaseEntity;
import work.growindia.entity.UserAccount;
import java.util.List;

@Entity
@Table(name = "worker_profiles")
@Getter
@Setter
public class WorkerProfile extends BaseEntity {

    /* ---------------- IDENTITY ---------------- */

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount userAccount;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 50)
    private String primarySkill; // e.g. Electrician, Nurse

    @Column(length = 500)
    private String bio;

    /* ---------------- STATUS ---------------- */

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private WorkerOnboardingStatus onboardingStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private WorkerVerificationStatus verificationStatus;

    @Column(nullable = false)
    private boolean active = false; // admin controlled

    /* ---------------- JSONB (MVP SAFE) ---------------- */

//    @JdbcTypeCode(SqlTypes.JSON)
//    @Column(columnDefinition = "jsonb")
    private List<String> experience;

//    @JdbcTypeCode(SqlTypes.JSON)
//    @Column(columnDefinition = "jsonb")
    private List<String> certifications;

//    @JdbcTypeCode(SqlTypes.JSON)
//    @Column(columnDefinition = "jsonb")
    private List<String> workProofs;

//    @JdbcTypeCode(SqlTypes.JSON)
//    @Column(columnDefinition = "jsonb")
    private List<String>referenceContacts;

}
