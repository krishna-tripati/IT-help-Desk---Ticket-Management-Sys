package IT_HelpDesk.ExceptionHandling;

public class CategoryAlreadyExistsException extends RuntimeException {
    public CategoryAlreadyExistsException() {
        super("Category Name already exists");
    }
}
