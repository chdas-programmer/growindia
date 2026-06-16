package work.growindia.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import work.growindia.dto.CreateSubCategoryRequest;
import work.growindia.dto.SubCategoryResponse;
import work.growindia.dto.UpdateSubCategoryRequest;
import work.growindia.entity.SubCategory;
import work.growindia.service.SubCategoryService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sub-categories")
@RequiredArgsConstructor
public class SubCategoryController {

    private final SubCategoryService subCategoryService;

    @PostMapping
    public ResponseEntity<SubCategoryResponse> create(
            @Valid @RequestBody CreateSubCategoryRequest request
    ) {
        return ResponseEntity.ok(subCategoryService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<SubCategoryResponse>> getAll() {
        return ResponseEntity.ok(subCategoryService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubCategory> getById(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(subCategoryService.getById(id));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<SubCategoryResponse>> getByCategory(
            @PathVariable UUID categoryId
    ) {
        return ResponseEntity.ok(subCategoryService.getByCategory(categoryId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubCategoryResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateSubCategoryRequest request
    ) {
        return ResponseEntity.ok(subCategoryService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable UUID id
    ) {
        subCategoryService.delete(id);
        return ResponseEntity.ok("SubCategory deleted successfully");
    }
}
