package work.growindia.service;

import work.growindia.dto.CreateSubCategoryRequest;
import work.growindia.dto.SubCategoryResponse;
import work.growindia.dto.UpdateSubCategoryRequest;
import work.growindia.entity.SubCategory;

import java.util.List;
import java.util.UUID;

public interface SubCategoryService {

    SubCategoryResponse create(CreateSubCategoryRequest request);

    List<SubCategoryResponse> getAll();

    SubCategory getById(UUID id);

    List<SubCategoryResponse> getByCategory(UUID categoryId);

    SubCategoryResponse update(UUID id, UpdateSubCategoryRequest request);

    void delete(UUID id);
}
