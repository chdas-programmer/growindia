package work.growindia.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import work.growindia.dto.BlockedDateResponse;
import work.growindia.dto.CreateBlockedDateRequest;
import work.growindia.service.WorkerBlockedDateService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/worker-blocked-dates")
@RequiredArgsConstructor
public class WorkerBlockedDateController {

    private final WorkerBlockedDateService blockedDateService;

    @PostMapping
    public ResponseEntity<BlockedDateResponse> addBlockedDate(
            @Valid @RequestBody CreateBlockedDateRequest request) {

        return ResponseEntity.ok(
                blockedDateService.addBlockedDate(request)
        );
    }

    @GetMapping("/{workerProfileId}")
    public ResponseEntity<List<BlockedDateResponse>> getBlockedDates(
            @PathVariable UUID workerProfileId) {

        return ResponseEntity.ok(
                blockedDateService.getBlockedDates(workerProfileId)
        );
    }

    @DeleteMapping("/{workerProfileId}/{blockedDateId}")
    public ResponseEntity<Void> deleteBlockedDate(
            @PathVariable UUID workerProfileId,
            @PathVariable UUID blockedDateId) {

        blockedDateService.removeBlockedDate(workerProfileId, blockedDateId);
        return ResponseEntity.noContent().build();
    }
}
