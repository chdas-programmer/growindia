package work.growindia.service;

import work.growindia.dto.BlockedDateResponse;
import work.growindia.dto.CreateBlockedDateRequest;

import java.util.List;
import java.util.UUID;

public interface WorkerBlockedDateService {

    BlockedDateResponse addBlockedDate(CreateBlockedDateRequest request);

    List<BlockedDateResponse> getBlockedDates(UUID workerProfileId);

    void removeBlockedDate(UUID workerProfileId, UUID blockedDateId);
}
