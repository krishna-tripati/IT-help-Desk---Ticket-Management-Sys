package IT_HelpDesk.ExceptionHandling;

public class TechnicianAlreadyExistsException extends RuntimeException{
    public TechnicianAlreadyExistsException( ) {
        super("Technician Already Exists");
    }
}
