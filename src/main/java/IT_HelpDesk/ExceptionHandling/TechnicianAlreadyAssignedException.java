package IT_HelpDesk.ExceptionHandling;

public class TechnicianAlreadyAssignedException extends RuntimeException{
    public TechnicianAlreadyAssignedException(){
        super("Technician Already Assigned");
    }
}
