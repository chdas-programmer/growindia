package work.growindia.entity;

import work.growindia.entity.DocumentType;
import work.growindia.entity.BaseEntity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "customer_verifications",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_customer_active_verification",
                        columnNames = {"customer_profile_id", "status"}
                )
        }
)
@Getter
@Setter
public class CustomerVerification extends BaseEntity {

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_profile_id", nullable = false)
    private CustomerProfile customerProfile;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private DocumentType documentType;

    @Column(nullable = false, length = 100)
    private String documentNumberMasked;
    // NEVER store raw Aadhaar / PAN

    @Column(nullable = false)
    private String documentFrontUrl;

    private String documentBackUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private VerificationStatus status;

    private String rejectionReason;

    @Column(length = 100)
    private String verifiedByAdminId;

    private java.time.Instant verifiedAt;


}
