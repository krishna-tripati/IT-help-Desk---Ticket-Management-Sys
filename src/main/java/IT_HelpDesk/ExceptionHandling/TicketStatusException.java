package IT_HelpDesk.ExceptionHandling;

public class TicketStatusException extends RuntimeException{
    public TicketStatusException(String message){
        super("Ticket Status must be --> "+message);
    }
}
