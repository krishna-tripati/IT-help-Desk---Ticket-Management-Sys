package IT_HelpDesk.Controller;

import IT_HelpDesk.DTO.*;
import IT_HelpDesk.ExceptionHandling.CategoryAlreadyExistsException;
import IT_HelpDesk.Service.CategoryService;
import IT_HelpDesk.Service.TechnicianProfileService;
import IT_HelpDesk.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService){
        this.userService = userService;

    }
       // Admin -- User
    @GetMapping("/users")
    public ResponseEntity<List<UserResponseDto>> getAllUsers(){
        List<UserResponseDto> userResponse= userService.getAllUsers();
        return ResponseEntity.ok(userResponse);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserResponseDto> getByUserId(@PathVariable ("id") int userId){
        UserResponseDto userResponse = userService.getByUserId(userId);
        return ResponseEntity.ok(userResponse);
    }

    @DeleteMapping("/user/delete/{id}")
    public ResponseEntity<String> deleteByUserId(@PathVariable ("id") int userId){
       String msg= userService.deleteUserById(userId);
       return ResponseEntity.ok(msg);
    }




}
