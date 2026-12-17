package IT_HelpDesk.ExceptionHandling;

public class TicketNotFoundException extends RuntimeException {
    public TicketNotFoundException(long ticketId) {
        super("Ticket with id " + ticketId + " not found");
    }
}
