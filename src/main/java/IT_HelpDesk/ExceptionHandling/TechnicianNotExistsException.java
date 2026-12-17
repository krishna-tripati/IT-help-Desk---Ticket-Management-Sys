package IT_HelpDesk.ExceptionHandling;

public class TechnicianNotExistsException extends RuntimeException{
    public TechnicianNotExistsException(int id) {
        super("The technician with id " + id + " does not exist");
    }
}
