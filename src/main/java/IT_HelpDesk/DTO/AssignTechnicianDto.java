package IT_HelpDesk.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AssignTechnicianDto {

    @NotNull(message = "please enter employee Id")
    @Positive(message = "Ticket Id must be positive number")
    private long ticketId;
    @NotNull(message = "please enter employee Id")
    @Positive(message = "Technician Id must be positive number")
    private int technicianId;

    public AssignTechnicianDto() {
    }

    public long getTicketId() {
        return ticketId;
    }

    public void setTicketId(long ticketId) {
        this.ticketId = ticketId;
    }

    public int getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(int technicianId) {
        this.technicianId = technicianId;
    }
}
