package IT_HelpDesk.Respository;

import IT_HelpDesk.DTO.TicketResponseDto;
import IT_HelpDesk.Entity.Ticket;
import IT_HelpDesk.Enum.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByTicketStatus(TicketStatus ticketStatus);

     List<Ticket> findByTechnicianProfile_TechnicianIdAndTicketStatus(int technicianId, TicketStatus ticketStatus);


     // check ticket by useremail
    List<Ticket> findByEmployee_UserEmail(String email);
}
