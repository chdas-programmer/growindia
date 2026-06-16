package work.growindia.service;

import work.growindia.dto.CreateWorkerProfileRequest;
import work.growindia.dto.UpdateWorkerExtrasRequest;
import work.growindia.dto.WorkerProfileResponse;

import java.util.UUID;

public interface WorkerProfileService {

    WorkerProfileResponse createProfile(
            UUID userAccountId,
            CreateWorkerProfileRequest request
    );

    WorkerProfileResponse updateExtras(
            UUID userAccountId,
            UpdateWorkerExtrasRequest request
    );

    WorkerProfileResponse getByUser(UUID userAccountId);
}
