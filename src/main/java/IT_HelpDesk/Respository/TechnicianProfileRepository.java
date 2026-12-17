package IT_HelpDesk.Respository;

import IT_HelpDesk.Entity.TechnicianProfile;
import IT_HelpDesk.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TechnicianProfileRepository extends JpaRepository<TechnicianProfile, Integer> {

    boolean existsByUser_UserId(int userId);

   Optional<TechnicianProfile>  findByUser_UserId(int userId);

}
