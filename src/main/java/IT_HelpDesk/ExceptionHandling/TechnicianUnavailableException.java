package IT_HelpDesk.ExceptionHandling;

public class TechnicianUnavailableException extends RuntimeException{
   public TechnicianUnavailableException(){
        super("Technician Unavailable");
    }
}
