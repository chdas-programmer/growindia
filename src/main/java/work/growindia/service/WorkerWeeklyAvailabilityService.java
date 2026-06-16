package work.growindia.service;

import work.growindia.dto.AvailabilityResponse;
import work.growindia.dto.CreateAvailabilityRequest;

import java.util.List;
import java.util.UUID;

public interface WorkerWeeklyAvailabilityService {

    AvailabilityResponse createAvailability(CreateAvailabilityRequest request);

    List<AvailabilityResponse> getByWorker(UUID workerProfileId);

    void deleteAvailability(UUID availabilityId);
}
