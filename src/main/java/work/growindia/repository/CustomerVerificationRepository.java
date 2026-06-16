package work.growindia.repository;

import work.growindia.entity.CustomerVerification;
import work.growindia.entity.VerificationStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CustomerVerificationRepository
        extends JpaRepository<CustomerVerification, UUID> {

    Optional<CustomerVerification> findByCustomerProfileIdAndStatus(
            UUID customerProfileId,
            VerificationStatus status
    );
}
