package work.growindia.service.Impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.growindia.dto.CreateSubCategoryRequest;
import work.growindia.dto.SubCategoryResponse;
import work.growindia.dto.UpdateSubCategoryRequest;
import work.growindia.entity.Category;
import work.growindia.entity.SubCategory;
import work.growindia.repository.CategoryRepository;
import work.growindia.repository.SubCategoryRepository;
import work.growindia.service.SubCategoryService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class subCategoryServiceImpl implements SubCategoryService {

    private final SubCategoryRepository subCategoryRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public SubCategoryResponse create(CreateSubCategoryRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        SubCategory subCategory = new SubCategory();
        subCategory.setName(request.getName());
        subCategory.setActive(
                request.getActive() != null ? request.getActive() : true
        );
        subCategory.setCategory(category);

        SubCategory saved = subCategoryRepository.save(subCategory);

        return mapToResponse(saved);
    }

    @Override
    public List<SubCategoryResponse> getAll() {
        return subCategoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    public SubCategory getById(UUID id) {
        return subCategoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SubCategory not found"));

    }

    @Override
    public List<SubCategoryResponse> getByCategory(UUID categoryId) {
        List<SubCategory> sb=subCategoryRepository.findByCategoryId(categoryId);
        return subCategoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public SubCategoryResponse update(UUID id, UpdateSubCategoryRequest request) {

        SubCategory subCategory = getById(id);

        subCategory.setName(request.getName());

        if (request.getActive() != null) {
            subCategory.setActive(request.getActive());
        }

        SubCategory sb= subCategoryRepository.save(subCategory);
        return mapToResponse(sb);
    }

    @Override
    public void delete(UUID id) {

        SubCategory subCategory = getById(id);
        subCategoryRepository.delete(subCategory);
    }

    private SubCategoryResponse mapToResponse(SubCategory subCategory) {

        return SubCategoryResponse.builder()
                .id(subCategory.getId())
                .name(subCategory.getName())
                .active(subCategory.getActive())
                .categoryId(subCategory.getCategory().getId())
                .categoryName(subCategory.getCategory().getName())
                .build();
    }

}
