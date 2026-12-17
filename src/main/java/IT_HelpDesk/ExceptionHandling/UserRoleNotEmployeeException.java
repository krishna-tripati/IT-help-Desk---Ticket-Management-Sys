package IT_HelpDesk.ExceptionHandling;

public class UserRoleNotEmployeeException extends RuntimeException{

    public UserRoleNotEmployeeException(){
        super("User Role Not Employee Exception");
    }
}
