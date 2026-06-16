package work.growindia.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import work.growindia.dto.CreateProblemRequest;
import work.growindia.dto.ProblemResponse;
import work.growindia.service.ProblemService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/problems")
@RequiredArgsConstructor
public class ProblemController {

    private final ProblemService problemService;
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProblemResponse> createProblem(
            @Valid @RequestBody CreateProblemRequest request) {

        return ResponseEntity.ok(problemService.createProblem(request));
    }

    @GetMapping("/sub-category/{subCategoryId}")
    public ResponseEntity<List<ProblemResponse>> getProblemsBySubCategory(
            @PathVariable UUID subCategoryId) {

        return ResponseEntity.ok(
                problemService.getProblemsBySubCategory(subCategoryId)
        );
    }
}
