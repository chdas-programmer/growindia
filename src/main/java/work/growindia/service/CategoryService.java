package work.growindia.service;

import work.growindia.dto.CreateCategoryRequest;
import work.growindia.entity.Category;

import java.util.List;
import java.util.UUID;

public interface CategoryService {

    Category createCategory(CreateCategoryRequest request);

    List<Category> getAllCategories();

    Category getCategoryById(UUID id);

    void deleteCategory(UUID id);
}
