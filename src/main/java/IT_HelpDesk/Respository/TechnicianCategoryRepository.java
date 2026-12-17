package IT_HelpDesk.Respository;

import IT_HelpDesk.Entity.TechnicianCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TechnicianCategoryRepository extends JpaRepository<TechnicianCategory, Integer> {

   boolean existsByTechnicianProfile_TechnicianIdAndCategory_CategoryId(Integer technicianId, Integer categoryId);

}
