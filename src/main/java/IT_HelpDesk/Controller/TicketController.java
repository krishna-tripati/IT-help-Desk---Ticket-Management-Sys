package IT_HelpDesk.Controller;


import IT_HelpDesk.DTO.AssignTechnicianDto;
import IT_HelpDesk.DTO.TicketRequestDto;
import IT_HelpDesk.DTO.TicketResponseDto;
import IT_HelpDesk.Service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/ticket")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // get by ticket ID
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDto> getTicketById(@PathVariable long id) {
        TicketResponseDto ticketResponse = ticketService.getTicketById(id);
        return ResponseEntity.ok(ticketResponse);
    }

     // all tickets
    @GetMapping
    public ResponseEntity<List<TicketResponseDto>> getTickets() {
        List<TicketResponseDto> ticketsResponse= ticketService.getAllTickets();
        return ResponseEntity.ok(ticketsResponse);
    }

    // get Tickets by status OPEN and view to ticket
    @GetMapping("/open")
    public ResponseEntity<List<TicketResponseDto>> getTicketStatusOpen() {
        List<TicketResponseDto> ticketsResponse= ticketService.getTicketStatusOpen();
        return ResponseEntity.ok(ticketsResponse);
    }

   // Admin -> assign technician
    @PostMapping("/assign")
    public ResponseEntity<TicketResponseDto> assignTechnician(@Valid @RequestBody AssignTechnicianDto assignTechnicianDto) {
      TicketResponseDto ticketResponse = ticketService.assignTechnician(assignTechnicianDto);
      return ResponseEntity.ok(ticketResponse);
    }

    // Admin -> check list of Resolve Ticket
    @GetMapping("/resolve")
    public ResponseEntity<List<TicketResponseDto>> getTicketStatusResolve(){
        List<TicketResponseDto> ticketsResponse= ticketService.getTicketStatusResolve();
        return ResponseEntity.ok(ticketsResponse);
    }

    // Admin check list of Closed Ticket
    @GetMapping("/closed")
    public ResponseEntity<List<TicketResponseDto>> getTicketStatusClosed() {
        List<TicketResponseDto> ticketsResponse= ticketService.getTicketStatusClosed();
        return ResponseEntity.ok(ticketsResponse);
    }


}
