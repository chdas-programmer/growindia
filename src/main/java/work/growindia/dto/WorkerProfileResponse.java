package work.growindia.dto;

import lombok.Builder;
import lombok.Getter;
import work.growindia.entity.WorkerOnboardingStatus;
import work.growindia.entity.WorkerVerificationStatus;

import java.util.List;
import java.util.UUID;

@Getter
@Builder
public class WorkerProfileResponse {

    private UUID id;
    private UUID userAccountId;

    private String fullName;
    private String primarySkill;
    private String bio;

    private boolean active;
    private WorkerOnboardingStatus onboardingStatus;
    private WorkerVerificationStatus verificationStatus;

    private List<String> experience;
    private List<String> certifications;
    private List<String> workProofs;
    private List<String> references;
}
