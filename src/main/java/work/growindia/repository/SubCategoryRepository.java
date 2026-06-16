package work.growindia.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import work.growindia.entity.Problem;
import work.growindia.entity.SubCategory;

import java.util.List;
import java.util.UUID;

public interface  SubCategoryRepository extends JpaRepository<SubCategory, UUID> {

    List<SubCategory> findByCategoryId(UUID categoryId);
}
