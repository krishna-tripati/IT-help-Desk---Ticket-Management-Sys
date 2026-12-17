package IT_HelpDesk.ExceptionHandling;

public class UserEmailNotExistsException extends RuntimeException {

    public UserEmailNotExistsException(String email) {
        super("Could not find user with email " + email);
    }
}
