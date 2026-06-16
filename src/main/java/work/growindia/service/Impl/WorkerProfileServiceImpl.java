package work.growindia.service.Impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.growindia.entity.UserAccount;
import work.growindia.repository.UserAccountRepository;
import work.growindia.dto.*;
import work.growindia.entity.*;
//import work.growindia.exception.*;
import work.growindia.repository.WorkerProfileRepository;
import work.growindia.service.WorkerProfileService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkerProfileServiceImpl implements WorkerProfileService {

    private final WorkerProfileRepository workerRepo;
    private final UserAccountRepository userRepo;
    private final ObjectMapper objectMapper;

    @Override
    public WorkerProfileResponse createProfile(UUID userAccountId,
                                               CreateWorkerProfileRequest req) {

        if (workerRepo.findByUserAccountId(userAccountId).isPresent()) {
            throw new RuntimeException(
                    "Worker profile already exists"
            );
        }

        UserAccount user = userRepo.findById(userAccountId)
                .orElseThrow(() ->
                        new RuntimeException("User account not found")
                );

        WorkerProfile worker = new WorkerProfile();
        worker.setUserAccount(user);
        worker.setFullName(req.getFullName());
        worker.setPrimarySkill(req.getPrimarySkill());
        worker.setBio(req.getBio());

        worker.setOnboardingStatus(WorkerOnboardingStatus.PROFILE_CREATED);
        worker.setVerificationStatus(WorkerVerificationStatus.NOT_SUBMITTED);
        worker.setActive(false);

        workerRepo.save(worker);
        return map(worker);
    }

    @Override
    public WorkerProfileResponse updateExtras(UUID userAccountId,
                                              UpdateWorkerExtrasRequest req) {

        WorkerProfile worker = workerRepo.findByUserAccountId(userAccountId)
                .orElseThrow(() ->
                        new RuntimeException("Worker profile not found")
                );

        worker.setExperience(req.getExperience());
        worker.setCertifications(req.getFications());
        worker.setWorkProofs(req.getWorkProofs());
        worker.setReferenceContacts(req.getReferencesContacts());

        worker.setOnboardingStatus(WorkerOnboardingStatus.PROFILE_CREATED);

        workerRepo.save(worker);
        return map(worker);
    }

    @Override
    public WorkerProfileResponse getByUser(UUID userAccountId) {

        WorkerProfile worker = workerRepo.findByUserAccountId(userAccountId)
                .orElseThrow(() ->
                        new RuntimeException("Worker profile not found")
                );

        return map(worker);
    }

    /* ---------------- HELPERS ---------------- */

    private String toJson(Object obj) {
        try {
            return obj == null ? null : objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException("Invalid JSON data");
        }
    }

    private Object fromJson(String json) {
        try {
            return json == null ? null : objectMapper.readValue(json, Object.class);
        } catch (Exception e) {
            return null;
        }
    }

    private WorkerProfileResponse map(WorkerProfile w) {
        return WorkerProfileResponse.builder()
                .id(w.getId())
                .userAccountId(w.getUserAccount().getId())
                .fullName(w.getFullName())
                .primarySkill(w.getPrimarySkill())
                .bio(w.getBio())
                .active(w.isActive())
                .onboardingStatus(w.getOnboardingStatus())
                .verificationStatus(w.getVerificationStatus())
                .experience(w.getExperience())
                .certifications(w.getCertifications())
                .workProofs(w.getWorkProofs())
                .references(w.getReferenceContacts())
                .build();
    }
}
