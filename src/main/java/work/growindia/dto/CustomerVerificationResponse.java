package work.growindia.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
public class CustomerVerificationResponse {

    private UUID id;
    private String documentType;
    private String status;
    private String rejectionReason;
    private Instant verifiedAt;
}
