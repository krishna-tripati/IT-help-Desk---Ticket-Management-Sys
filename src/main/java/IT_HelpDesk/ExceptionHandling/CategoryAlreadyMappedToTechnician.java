package IT_HelpDesk.ExceptionHandling;

public class CategoryAlreadyMappedToTechnician extends RuntimeException{
    public CategoryAlreadyMappedToTechnician(String categoryName){
        super(categoryName +" Category Already Mapped to Technician" );
    }

}
