package work.growindia.repository;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import work.growindia.entity.Problem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface  ProblemRepository extends JpaRepository<Problem, UUID> {
    List<Problem> findBySubCategoryIdAndActiveTrue(UUID subCategoryId);

}
