package IT_HelpDesk.ExceptionHandling;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException(int categoryId) {
        super("Category with id " + categoryId + " not found");
    }
}
