package work.growindia.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.growindia.dto.AvailabilityResponse;
import work.growindia.dto.CreateAvailabilityRequest;
import work.growindia.entity.WorkerProfile;
import work.growindia.entity.WorkerWeeklyAvailability;
import work.growindia.repository.WorkerProfileRepository;
import work.growindia.repository.WorkerWeeklyAvailabilityRepository;
import work.growindia.service.WorkerWeeklyAvailabilityService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkerWeeklyAvailabilityServiceImpl
        implements WorkerWeeklyAvailabilityService {

    private final WorkerWeeklyAvailabilityRepository availabilityRepository;
    private final WorkerProfileRepository workerProfileRepository;

    @Override
    public AvailabilityResponse createAvailability(CreateAvailabilityRequest request) {

        if (request.endTime().isBefore(request.startTime())
                || request.endTime().equals(request.startTime())) {
            throw new RuntimeException("End time must be after start time");
        }

        WorkerProfile workerProfile = workerProfileRepository
                .findById(request.workerProfileId())
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        // Check duplicate slot
        boolean exists = availabilityRepository
                .existsByWorkerProfileIdAndDayOfWeekAndStartTimeAndEndTime(
                        request.workerProfileId(),
                        request.dayOfWeek(),
                        request.startTime(),
                        request.endTime()
                );

        if (exists) {
            throw new RuntimeException("This time slot already exists");
        }

        // Check overlapping slot
        var sameDaySlots = availabilityRepository
                .findByWorkerProfileIdAndDayOfWeek(
                        request.workerProfileId(),
                        request.dayOfWeek()
                );

        for (var slot : sameDaySlots) {
            boolean overlaps =
                    request.startTime().isBefore(slot.getEndTime()) &&
                            request.endTime().isAfter(slot.getStartTime());

            if (overlaps) {
                throw new RuntimeException("Time slot overlaps with existing slot");
            }
        }

        WorkerWeeklyAvailability availability = new WorkerWeeklyAvailability();
        availability.setWorkerProfile(workerProfile);
        availability.setDayOfWeek(request.dayOfWeek());
        availability.setStartTime(request.startTime());
        availability.setEndTime(request.endTime());
        availability.setActive(request.active());

        WorkerWeeklyAvailability saved = availabilityRepository.save(availability);

        return mapToResponse(saved);
    }

    @Override
    public List<AvailabilityResponse> getByWorker(UUID workerProfileId) {
        return availabilityRepository.findByWorkerProfileId(workerProfileId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void deleteAvailability(UUID availabilityId) {
        availabilityRepository.deleteById(availabilityId);
    }

    private AvailabilityResponse mapToResponse(WorkerWeeklyAvailability entity) {
        return new AvailabilityResponse(
                entity.getId(),
                entity.getDayOfWeek(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getActive()
        );
    }
}
