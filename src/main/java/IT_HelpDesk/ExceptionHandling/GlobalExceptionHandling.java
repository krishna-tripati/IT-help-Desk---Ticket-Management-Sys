package IT_HelpDesk.ExceptionHandling;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling {

     @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationException(MethodArgumentNotValidException ex){
         String message = ex.getBindingResult().getFieldError().getDefaultMessage();
         return ResponseEntity.badRequest().body(message);
     }

     @ExceptionHandler(UserNotFoundException.class)
     public ResponseEntity<String> handleUserNotFoundException(UserNotFoundException ex){
         return ResponseEntity.badRequest().body(ex.getMessage());
     }

     @ExceptionHandler(CategoryNotFoundException.class)
     public ResponseEntity<String> handleCategoryNotFoundException(CategoryNotFoundException ex){
         return ResponseEntity.badRequest().body(ex.getMessage());
     }

     @ExceptionHandler(CategoryAlreadyExistsException.class)
     public ResponseEntity<String> handleCategoryAlreadyExistsException(CategoryAlreadyExistsException ex){
         return ResponseEntity.badRequest().body(ex.getMessage());
     }

     @ExceptionHandler(TechnicianAlreadyExistsException.class)
     public ResponseEntity<String> handleTechnicianAlreadyExistsException(TechnicianAlreadyExistsException ex){
         return ResponseEntity.ok().body(ex.getMessage());
     }

     @ExceptionHandler(UserRoleNotEmployeeException.class)
     public ResponseEntity<String> handleUserRoleNotException(UserRoleNotEmployeeException ex){
         return ResponseEntity.ok().body(ex.getMessage());
     }

     @ExceptionHandler(TechnicianNotExistsException.class)
     public ResponseEntity<String> handleTechnicianNotExistsException(TechnicianNotExistsException ex){
         return ResponseEntity.ok().body(ex.getMessage());
     }

     @ExceptionHandler(CategoryAlreadyMappedToTechnician.class)
     public ResponseEntity<String> handleTechnicianAlreadyMapped(CategoryAlreadyMappedToTechnician ex){
         return ResponseEntity.ok().body(ex.getMessage());
     }

     @ExceptionHandler(CategoryDeactiveException.class)
    public ResponseEntity<String> handleCategoryDeactiveException(CategoryDeactiveException ex){
         return ResponseEntity.ok().body(ex.getMessage());
     }

     @ExceptionHandler(TicketNotFoundException.class)
     public ResponseEntity<String> handleTicketNotFoundException(TicketNotFoundException ex){
         return ResponseEntity.badRequest().body(ex.getMessage());
     }

     @ExceptionHandler(TechnicianAlreadyAssignedException.class)
    public ResponseEntity<String> handleTicketStatusException(TechnicianAlreadyAssignedException ex){
         return ResponseEntity.badRequest().body(ex.getMessage());
     }

     @ExceptionHandler(TechnicianUnavailableException.class)
    public ResponseEntity<String> handleTechnicianUnavailableException(TechnicianUnavailableException ex){
         return ResponseEntity.badRequest().body(ex.getMessage());
     }

     @ExceptionHandler(TechnicianNotMappedToCategory.class)
    public ResponseEntity<String> handleTechnicianNotMapped(TechnicianNotMappedToCategory ex){
         return ResponseEntity.badRequest().body(ex.getMessage());
     }

     @ExceptionHandler(UserEmailNotExistsException.class)
     public ResponseEntity<String> handleUserEmailNotExistsException(UserEmailNotExistsException ex){
         return ResponseEntity.badRequest().body(ex.getMessage());
     }

     @ExceptionHandler(TicketStatusException.class)
     public ResponseEntity<String> handleTicketStatusException(TicketStatusException ex){
         return ResponseEntity.ok().body(ex.getMessage());
     }
}
