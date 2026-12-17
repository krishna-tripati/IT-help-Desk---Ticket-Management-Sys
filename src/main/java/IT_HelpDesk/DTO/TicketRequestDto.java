package IT_HelpDesk.DTO;

import IT_HelpDesk.Enum.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class TicketRequestDto {

    @NotBlank(message = "Ticket Title Required")
    private String ticketTitle;
    private String ticketDescription;


    // select category id
    @NotNull(message = "please enter category Id")
    @Positive(message = "Category Id greater than zero")
    private int categoryId;

    private TicketPriority priority;

    public TicketRequestDto() {
    }

    public String getTicketTitle() {
        return ticketTitle;
    }

    public void setTicketTitle(String ticketTitle) {
        this.ticketTitle = ticketTitle;
    }

    public String getTicketDescription() {
        return ticketDescription;
    }

    public void setTicketDescription(String ticketDescription) {
        this.ticketDescription = ticketDescription;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public TicketPriority getPriority() {
        return priority;
    }

    public void setPriority(TicketPriority priority) {
        this.priority = priority;
    }
}
