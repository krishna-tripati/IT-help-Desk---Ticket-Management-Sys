package IT_HelpDesk.Controller;

import IT_HelpDesk.DTO.*;
import IT_HelpDesk.EmployeeTicketDto.ViewTickets;
import IT_HelpDesk.Service.AuthService;
import IT_HelpDesk.Service.EmployeeTicketManagement;
import IT_HelpDesk.Service.TicketService;
import IT_HelpDesk.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    private final TicketService ticketService;
    private final AuthService authService;
    private final EmployeeTicketManagement employeeTicketManagement;

    public UserController(UserService userService, TicketService ticketService, AuthService authService, EmployeeTicketManagement employeeTicketManagement) {
        this.userService = userService;
        this.ticketService = ticketService;
        this.authService = authService;
        this.employeeTicketManagement = employeeTicketManagement;
    }


    @PostMapping("/registration")
    public ResponseEntity<UserResponseDto> UserRegistration(@Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponseDto userResponseDto = userService.userRegistration(userRequestDto);
        return ResponseEntity.ok(userResponseDto);
    }

    //user login
    @PostMapping("/login")
    public ResponseEntity<String> UserLogin(@Valid @RequestBody LoginDto login) {
        return ResponseEntity.ok(authService.login(login));
    }


   // login ->  user profile
    @GetMapping("/profile")
   public ResponseEntity<ProfileResponseDto> myProfile(@AuthenticationPrincipal UserDetails userDetails){

       ProfileResponseDto profile= userService.myProfile(userDetails.getUsername());
       return ResponseEntity.ok(profile);
   }



    // user update
    @PutMapping("/update")
   public ResponseEntity<UserResponseDto> updateProfile(@Valid @RequestBody UpdateUserProfileDto updateProfile,
                                                        @AuthenticationPrincipal UserDetails userDetails){

        UserResponseDto userResponseDto = userService.updateProfile(updateProfile,userDetails.getUsername());

        return ResponseEntity.ok(userResponseDto);
   }



    //user -> raise ticket
    @PostMapping("/ticket")
    public ResponseEntity<TicketResponseDto> createTicket(@Valid @RequestBody TicketRequestDto ticketRequestDto,
                                                          @AuthenticationPrincipal  UserDetails userDetails) {
        TicketResponseDto ticketResponseDto = ticketService.createTicket(ticketRequestDto, userDetails.getUsername());
        return ResponseEntity.ok(ticketResponseDto);
    }


    // users raised ticket - view tickets
    @GetMapping("/ticket")
    public ResponseEntity<List<ViewTickets>> viewTickets(@AuthenticationPrincipal UserDetails userDetails){
       List<ViewTickets> tickets=employeeTicketManagement.viewTickets(userDetails.getUsername());

         return ResponseEntity.ok(tickets);

    }

    //user Resolved ticket --> to closed status
     @PutMapping("/ticket/{id}/closed")
    public ResponseEntity<String> closeTicket(@PathVariable long id,
                                              @AuthenticationPrincipal UserDetails userDetails){
        String msg= employeeTicketManagement.closedTicket(userDetails.getUsername(),id);
        return ResponseEntity.ok(msg);
     }

}
