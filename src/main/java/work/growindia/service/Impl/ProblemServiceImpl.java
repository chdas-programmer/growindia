package work.growindia.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.growindia.dto.CreateProblemRequest;
import work.growindia.dto.ProblemResponse;
import work.growindia.entity.Problem;
import work.growindia.entity.SubCategory;
import work.growindia.repository.ProblemRepository;
import work.growindia.repository.SubCategoryRepository;
import work.growindia.service.ProblemService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProblemServiceImpl implements ProblemService {

    private final ProblemRepository problemRepository;
    private final SubCategoryRepository subCategoryRepository;

    @Override
    public ProblemResponse createProblem(CreateProblemRequest request) {

        if (request.minPrice().compareTo(request.maxPrice()) > 0) {
            throw new RuntimeException("Min price cannot be greater than max price");
        }

        SubCategory subCategory = subCategoryRepository.findById(request.subCategoryId())
                .orElseThrow(() -> new RuntimeException("SubCategory not found"));

        Problem problem = new Problem();
        problem.setTitle(request.title());
        problem.setMinPrice(request.minPrice());
        problem.setMaxPrice(request.maxPrice());
        problem.setDescription(request.description());
        problem.setSubCategory(subCategory);

        Problem saved = problemRepository.save(problem);

        return mapToResponse(saved);
    }

    @Override
    public List<ProblemResponse> getProblemsBySubCategory(UUID subCategoryId) {
        return problemRepository
                .findBySubCategoryIdAndActiveTrue(subCategoryId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ProblemResponse mapToResponse(Problem problem) {
        return new ProblemResponse(
                problem.getId(),
                problem.getTitle(),
                problem.getMinPrice(),
                problem.getMaxPrice(),
                problem.getDescription(),
                problem.getActive()
        );
    }
}
