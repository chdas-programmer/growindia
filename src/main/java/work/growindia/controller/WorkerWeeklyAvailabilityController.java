package work.growindia.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import work.growindia.dto.AvailabilityResponse;
import work.growindia.dto.CreateAvailabilityRequest;
import work.growindia.service.WorkerWeeklyAvailabilityService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/worker-availability")
@RequiredArgsConstructor
public class WorkerWeeklyAvailabilityController {

    private final WorkerWeeklyAvailabilityService availabilityService;

    @PostMapping
    public ResponseEntity<AvailabilityResponse> create(
            @Valid @RequestBody CreateAvailabilityRequest request) {

        return ResponseEntity.ok(
                availabilityService.createAvailability(request)
        );
    }

    @GetMapping("/{workerProfileId}")
    public ResponseEntity<List<AvailabilityResponse>> getByWorker(
            @PathVariable UUID workerProfileId) {

        return ResponseEntity.ok(
                availabilityService.getByWorker(workerProfileId)
        );
    }

    @DeleteMapping("/{availabilityId}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID availabilityId) {

        availabilityService.deleteAvailability(availabilityId);
        return ResponseEntity.noContent().build();
    }
}
