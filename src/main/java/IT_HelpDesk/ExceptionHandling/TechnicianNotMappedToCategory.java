package IT_HelpDesk.ExceptionHandling;

public class TechnicianNotMappedToCategory extends RuntimeException{
    public TechnicianNotMappedToCategory(){
        super("Technician not mapped to category");
    }
}
