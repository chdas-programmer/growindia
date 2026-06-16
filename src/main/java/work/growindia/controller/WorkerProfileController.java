package work.growindia.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import work.growindia.dto.*;
import work.growindia.service.WorkerProfileService;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/workers")
@RequiredArgsConstructor
public class WorkerProfileController {

    private final WorkerProfileService workerProfileService;

    @PostMapping("/{userAccountId}/profile")
    public WorkerProfileResponse create(
            @PathVariable UUID userAccountId,
            @RequestBody @Valid CreateWorkerProfileRequest request
    ) {
        return workerProfileService.createProfile(userAccountId, request);
    }

    @PutMapping("/{userAccountId}/extras")
    public WorkerProfileResponse updateExtras(
            @PathVariable UUID userAccountId,
            @RequestBody UpdateWorkerExtrasRequest request
    ) {
        return workerProfileService.updateExtras(userAccountId, request);
    }

    @GetMapping("/{userAccountId}/profile")
    public WorkerProfileResponse get(
            @PathVariable UUID userAccountId
    ) {
        return workerProfileService.getByUser(userAccountId);
    }
}
