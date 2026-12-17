package IT_HelpDesk.Service;

import IT_HelpDesk.DTO.AssignTechnicianDto;
import IT_HelpDesk.DTO.TicketRequestDto;
import IT_HelpDesk.DTO.TicketResponseDto;
import IT_HelpDesk.Entity.Category;
import IT_HelpDesk.Entity.TechnicianProfile;
import IT_HelpDesk.Entity.Ticket;
import IT_HelpDesk.Entity.User;
import IT_HelpDesk.Enum.AvailabilityStatus;
import IT_HelpDesk.Enum.TicketStatus;
import IT_HelpDesk.ExceptionHandling.*;
import IT_HelpDesk.Respository.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import java.util.List;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final TechnicianProfileRepository technicianProfileRepository;
    private  final TechnicianCategoryRepository technicianCategoryRepository;

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository, CategoryRepository categoryRepository, TechnicianProfileRepository technicianProfileRepository, TechnicianCategoryRepository technicianCategoryRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.technicianProfileRepository = technicianProfileRepository;
        this.technicianCategoryRepository = technicianCategoryRepository;
    }


    //User -> creating a ticket
    public TicketResponseDto createTicket(TicketRequestDto ticketRequest, String email) {
        User user= userRepository.findByUserEmail(email).orElseThrow(()-> new UserEmailNotExistsException(email));

        Ticket ticket = mapToTicket(ticketRequest, user);
       return mapToTicketResponse(ticketRepository.save(ticket));
    }

    // map to ticket entity
    public Ticket mapToTicket(TicketRequestDto ticketRequest, User user) {
        Ticket ticket = new Ticket();
        Category category= categoryRepository.findById(ticketRequest.getCategoryId()).orElseThrow(()-> new CategoryNotFoundException(ticketRequest.getCategoryId()));

        ticket.setTicketTitle(ticketRequest.getTicketTitle());
        ticket.setTicketDescription(ticketRequest.getTicketDescription());
        ticket.setEmployee(user);
        ticket.setCategory(category);
        ticket.setTicketStatus(TicketStatus.OPEN);
        ticket.setTicketPriority(ticketRequest.getPriority());
        ticket.setCreatedDate(LocalDateTime.now());
        ticket.setUpdatedDate(LocalDateTime.now());
        return ticket;
    }

    // map to ticket response

    public TicketResponseDto mapToTicketResponse(Ticket ticket) {
        TicketResponseDto ticketResponse = new TicketResponseDto();
        ticketResponse.setTicketId(ticket.getTicketId());
        ticketResponse.setTicketTitle(ticket.getTicketTitle());
        ticketResponse.setTicketDescription(ticket.getTicketDescription());
        ticketResponse.setEmployeeId(ticket.getEmployee().getUserId());
        ticketResponse.setEmployeeName(ticket.getEmployee().getUserFirstName());
        ticketResponse.setCategoryName(ticket.getCategory().getCategoryName());
        ticketResponse.setTicketStatus(ticket.getTicketStatus());
        ticketResponse.setTicketPriority(ticket.getTicketPriority());
        ticketResponse.setCreatedDate(ticket.getCreatedDate());
        ticketResponse.setUpdatedDate(ticket.getUpdatedDate());
        return ticketResponse;
    }

    // Admin -> get all tickets
    public List<TicketResponseDto> getAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        return tickets.stream().map(this::mapToTicketResponse).toList();
    }

    // Admin -> get by ticket Id
    public TicketResponseDto getTicketById(long ticketId) {
        Ticket ticket= ticketRepository.findById(ticketId).orElseThrow(()-> new TicketNotFoundException(ticketId));
        return mapToTicketResponse(ticket);
    }


    // Admin open ticket -> view ticket and assign
    public List<TicketResponseDto> getTicketStatusOpen(){
        List<Ticket>  tickets= ticketRepository.findByTicketStatus(TicketStatus.OPEN);
        return tickets.stream().map(this::mapToTicketResponse).toList();

    }


    // Admin ->  assign Technician
    @Transactional
    public TicketResponseDto assignTechnician(AssignTechnicianDto assignTechnician) {
        //check ticket exists or not
        Ticket ticket= ticketRepository.findById(assignTechnician.getTicketId()).orElseThrow(()-> new TicketNotFoundException(assignTechnician.getTicketId()));
        //  check technician exists
        TechnicianProfile profile=technicianProfileRepository.findById(assignTechnician.getTechnicianId()).orElseThrow(()-> new TechnicianNotExistsException(assignTechnician.getTechnicianId()));

        //check ticket is still open
        if(!TicketStatus.OPEN.equals(ticket.getTicketStatus())){
          throw  new TechnicianAlreadyAssignedException();
        }

        //check technician available
         if(!AvailabilityStatus.UNAVAILABLE.equals(profile.getAvailabilityStatus())){
             throw new TechnicianUnavailableException();
         }

         //check technician mapped to the category
        if(!technicianCategoryRepository.existsByTechnicianProfile_TechnicianIdAndCategory_CategoryId
                (profile.getTechnicianId(), ticket.getCategory().getCategoryId())){

            throw new TechnicianNotMappedToCategory();
        }

        ticket.setTechnicianProfile(profile);
        profile.setAvailabilityStatus(AvailabilityStatus.BUSY);
        ticket.setTicketStatus(TicketStatus.ASSIGNED);
        ticket.setUpdatedDate(LocalDateTime.now());

        technicianProfileRepository.save(profile);
        ticketRepository.save(ticket);
        return mapToTicketResponse(ticket);
    }

     // Technician ticket management => get ticket by assigned technician and ticket status Assigned
      public List<TicketResponseDto> getAssignedTickets(String email){

        // check user exits
        User user = userRepository.findByUserEmail(email).orElseThrow(()->
                new UserEmailNotExistsException(email));

        //check existing user are technician profile
         TechnicianProfile profile=technicianProfileRepository.findByUser_UserId(user.getUserId()).
                 orElseThrow(()-> new  TechnicianNotExistsException(user.getUserId()));

        List<Ticket>  tickets= ticketRepository.findByTechnicianProfile_TechnicianIdAndTicketStatus
                (profile.getTechnicianId(),TicketStatus.ASSIGNED);

        return tickets.stream().map(this::mapToTicketResponse).toList();
      }


     // Technician Ticket management -> only assign technician on ticket to work on (IN_PROGRESS)
    @Transactional
     public String startWork(long id, String email){

         // check user exits
         User user = userRepository.findByUserEmail(email).orElseThrow(()->
                 new UserEmailNotExistsException(email));

         //check existing user are technician profile
         TechnicianProfile profile=technicianProfileRepository.findByUser_UserId(user.getUserId()).
                 orElseThrow(()-> new TechnicianNotExistsException(user.getUserId()));

        Ticket  ticket= ticketRepository.findById(id).orElseThrow(()-> new TicketNotFoundException(id));

         //verify this ticket belongs to the logged in technician
         if (ticket.getTechnicianProfile()==null ||
              ticket.getTechnicianProfile().getTechnicianId() != profile.getTechnicianId()) {
             throw new AccessDeniedException("This ticket is not assigned to you");
         }


         // check ticket status --> only Assign ticket => to work
        if(!TicketStatus.ASSIGNED.equals(ticket.getTicketStatus())){
            throw  new TicketStatusException("ASSIGNED");
        }

        ticket.setTicketStatus(TicketStatus.IN_PROGRESS);
        ticket.setUpdatedDate(LocalDateTime.now());
        ticketRepository.save(ticket);
        return "Working on Problem || Ticket ID: "+ticket.getTicketId();
     }

    // Technician Ticket management -> ISSUE RESOLVED
    @Transactional
    public String resolved(long id, String email){

        // check user exits
        User user = userRepository.findByUserEmail(email).orElseThrow(()->
                new UserEmailNotExistsException(email));

        //check existing user are technician profile
        TechnicianProfile profile=technicianProfileRepository.findByUser_UserId(user.getUserId()).
                orElseThrow(()-> new TechnicianNotExistsException(user.getUserId()));

        Ticket  ticket= ticketRepository.findById(id).orElseThrow(()-> new TicketNotFoundException(id));

        //verify this ticket belongs to the logged in technician
        if (ticket.getTechnicianProfile()==null ||
                ticket.getTechnicianProfile().getTechnicianId() != profile.getTechnicianId()) {
            throw new AccessDeniedException("This ticket is not assigned to you");
        }

        // only In_PROGRESS ticket => to Resolve
        if(!TicketStatus.IN_PROGRESS.equals(ticket.getTicketStatus())){
            throw  new TicketStatusException("IN_PROGRESS");
        }

        ticket.setTicketStatus(TicketStatus.RESOLVED);
        ticket.setUpdatedDate(LocalDateTime.now());
        ticketRepository.save(ticket);
        return "Resolve Issue Successfully || Ticket ID: "+ticket.getTicketId();
    }


    // Admin --> check Resolve ticket
    public List<TicketResponseDto> getTicketStatusResolve(){
        List<Ticket>  tickets= ticketRepository.findByTicketStatus(TicketStatus.RESOLVED);
        return tickets.stream().map(this::mapToTicketResponse).toList();
    }


    //Admin --> check Closed Ticket
    public List<TicketResponseDto> getTicketStatusClosed(){
        List<Ticket>  tickets= ticketRepository.findByTicketStatus(TicketStatus.CLOSED);
        return tickets.stream().map(this::mapToTicketResponse).toList();
    }





}
