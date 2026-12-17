package IT_HelpDesk.Respository;

import IT_HelpDesk.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

  boolean existsByCategoryNameIgnoreCase(String categoryName);
  List<Category> findByActiveTrue();
  List<Category> findByActiveFalse();

}
