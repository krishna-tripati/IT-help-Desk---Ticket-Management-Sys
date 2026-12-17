package IT_HelpDesk.Controller;

import IT_HelpDesk.DTO.TicketResponseDto;
import IT_HelpDesk.Service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/technician")
public class TechnicianTicketManagementController {

    private  final TicketService ticketService;

    public TechnicianTicketManagementController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // check Assigned ticket to technician
    @GetMapping("/tickets/assigned")
    public ResponseEntity<List<TicketResponseDto>> getAssignedTickets(@AuthenticationPrincipal UserDetails user){
        String email = user.getUsername();
        List<TicketResponseDto> tickets= ticketService.getAssignedTickets(email);
        return ResponseEntity.ok(tickets);
    }


    // get by ticket ID
    @GetMapping("/ticket/{id}")
    public ResponseEntity<TicketResponseDto> getTicketById(@PathVariable long id) {
        TicketResponseDto ticketResponse = ticketService.getTicketById(id);
        return ResponseEntity.ok(ticketResponse);
    }

    // Implement Start Work (ASSIGNED → IN_PROGRESS)
    @PutMapping("/ticket/{id}/startwork")
    public ResponseEntity<String> startWork(@PathVariable long id,
                                            @AuthenticationPrincipal UserDetails user) {
      String msg= ticketService.startWork(id, user.getUsername());
      return ResponseEntity.ok(msg);
    }


    //Implement Resolve (IN_PROGRESS → RESOLVED)
    @PutMapping("/ticket/{id}/resolved")
    public ResponseEntity<String> resolvedTicket(@PathVariable long id,
                                                 @AuthenticationPrincipal UserDetails user) {
        String msg= ticketService.resolved(id, user.getUsername());
        return ResponseEntity.ok(msg);

    }




}
