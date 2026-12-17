package IT_HelpDesk.ExceptionHandling;

public class CategoryDeactiveException extends RuntimeException {

    public CategoryDeactiveException(int id) {
        super("Category "+ id+" is De-active");
    }
}
