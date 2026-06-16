package work.growindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import work.growindia.entity.Category;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    Optional<Category> findByName(String name);

    boolean existsByName(String name);
}
