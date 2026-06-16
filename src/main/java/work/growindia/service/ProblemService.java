package work.growindia.service;

import work.growindia.dto.CreateProblemRequest;
import work.growindia.dto.ProblemResponse;

import java.util.List;
import java.util.UUID;

public interface ProblemService {

    ProblemResponse createProblem(CreateProblemRequest request);

    List<ProblemResponse> getProblemsBySubCategory(UUID subCategoryId);
}
