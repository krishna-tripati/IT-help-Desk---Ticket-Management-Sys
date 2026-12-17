package IT_HelpDesk.Service;

import IT_HelpDesk.EmployeeTicketDto.ViewTickets;
import IT_HelpDesk.Entity.TechnicianProfile;
import IT_HelpDesk.Entity.Ticket;
import IT_HelpDesk.Enum.AvailabilityStatus;
import IT_HelpDesk.Enum.TicketStatus;
import IT_HelpDesk.ExceptionHandling.TicketNotFoundException;
import IT_HelpDesk.ExceptionHandling.TicketStatusException;
import IT_HelpDesk.Respository.TechnicianProfileRepository;
import IT_HelpDesk.Respository.TicketRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeTicketManagement {

    private final TicketRepository ticketRepository;
    private final TechnicianProfileRepository technicianProfileRepository;

    public EmployeeTicketManagement(TicketRepository ticketRepository, TechnicianProfileRepository technicianProfileRepository) {
        this.ticketRepository = ticketRepository;
        this.technicianProfileRepository = technicianProfileRepository;
    }

    public List<ViewTickets> viewTickets(String email) {

    List<Ticket> tickets = ticketRepository.findByEmployee_UserEmail(email);

    return tickets.stream().map(this::mapToViewTickets).toList();

    }

    public ViewTickets mapToViewTickets(Ticket ticket){
        ViewTickets viewTickets = new ViewTickets();

        viewTickets.setTicketId(ticket.getTicketId());
        viewTickets.setTicketTitle(ticket.getTicketTitle());
       viewTickets.setTicketDescription(ticket.getTicketDescription());

        viewTickets.setUserName(ticket.getEmployee().getUserFirstName());
        viewTickets.setUserEmail(ticket.getEmployee().getUserEmail());

        // if technician not assign -> doesn't return technician details
        if(ticket.getTechnicianProfile() != null){
            viewTickets.setTechnicianId(ticket.getTechnicianProfile().getTechnicianId());
            viewTickets.setTechnicianName(ticket.getTechnicianProfile().getUser().getUserFirstName());
        }

        viewTickets.setCategoryName(ticket.getCategory().getCategoryName());
        viewTickets.setTicketStatus(ticket.getTicketStatus());
        viewTickets.setTicketPriority(ticket.getTicketPriority());
        viewTickets.setCreatedDate(ticket.getCreatedDate());
        viewTickets.setUpdatedDate(ticket.getUpdatedDate());

        return viewTickets;
    }


    //user Closed Ticket
    @Transactional
    public String closedTicket(String email, long ticketId){

        Ticket ticket= ticketRepository.findById(ticketId).orElseThrow(()-> new TicketNotFoundException(ticketId));
        TechnicianProfile profile= technicianProfileRepository.findById(ticket.getTechnicianProfile().getTechnicianId()).get();

        // check ticket is belong to the user
        if(!ticket.getEmployee().getUserEmail().equals(email)){
            throw new AccessDeniedException("This ticket is not Raised by you");
        }

        // only Resolve Ticket to Closed
        if(!ticket.getTicketStatus().equals(TicketStatus.RESOLVED)){
            throw new TicketStatusException("RESOLVED");
        }

        profile.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        technicianProfileRepository.save(profile);

        ticket.setTicketStatus(TicketStatus.CLOSED);
        ticketRepository.save(ticket);

        return "Ticket has been closed";
    }
}
