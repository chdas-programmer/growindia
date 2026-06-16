package work.growindia.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import work.growindia.dto.BlockedDateResponse;
import work.growindia.dto.CreateBlockedDateRequest;
import work.growindia.entity.WorkerBlockedDate;
import work.growindia.entity.WorkerProfile;
import work.growindia.repository.WorkerBlockedDateRepository;
import work.growindia.repository.WorkerProfileRepository;
import work.growindia.service.WorkerBlockedDateService;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkerBlockedDateServiceImpl
        implements WorkerBlockedDateService {

    private final WorkerBlockedDateRepository blockedDateRepository;
    private final WorkerProfileRepository workerProfileRepository;

    @Override
    public BlockedDateResponse addBlockedDate(CreateBlockedDateRequest request) {

        if (request.blockedDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Cannot block past dates");
        }

        WorkerProfile worker = workerProfileRepository
                .findById(request.workerProfileId())
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        boolean exists = blockedDateRepository
                .existsByWorkerProfileIdAndBlockedDate(
                        request.workerProfileId(),
                        request.blockedDate()
                );

        if (exists) {
            throw new RuntimeException("Date already blocked");
        }

        WorkerBlockedDate blockedDate = new WorkerBlockedDate();
        blockedDate.setWorkerProfile(worker);
        blockedDate.setBlockedDate(request.blockedDate());

        WorkerBlockedDate saved = blockedDateRepository.save(blockedDate);

        return new BlockedDateResponse(
                saved.getId(),
                saved.getBlockedDate()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<BlockedDateResponse> getBlockedDates(UUID workerProfileId) {

        return blockedDateRepository
                .findByWorkerProfileId(workerProfileId)
                .stream()
                .map(entity ->
                        new BlockedDateResponse(
                                entity.getId(),
                                entity.getBlockedDate()
                        )
                )
                .toList();
    }

    @Override
    public void removeBlockedDate(UUID workerProfileId, UUID blockedDateId) {

        WorkerBlockedDate blockedDate = blockedDateRepository
                .findById(blockedDateId)
                .orElseThrow(() -> new RuntimeException("Blocked date not found"));

        if (!blockedDate.getWorkerProfile().getId().equals(workerProfileId)) {
            throw new RuntimeException("Unauthorized action");
        }

        blockedDateRepository.delete(blockedDate);
    }
}
