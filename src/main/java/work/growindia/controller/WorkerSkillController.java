package work.growindia.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import work.growindia.dto.CreateWorkerSkillRequest;
import work.growindia.service.WorkerSkillService;

@RestController
@RequestMapping("/api/v1/worker-skills")
@RequiredArgsConstructor
public class WorkerSkillController {

    private final WorkerSkillService workerSkillService;

    /**
     * Save or Replace Worker Skills
     */
    @PostMapping
    public ResponseEntity<String> saveWorkerSkills(
            @RequestBody CreateWorkerSkillRequest request
    ) {

        workerSkillService.saveWorkerSkills(request);

        return ResponseEntity.ok("Worker skills saved successfully");
    }
}
