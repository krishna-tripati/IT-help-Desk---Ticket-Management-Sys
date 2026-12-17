package IT_HelpDesk.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TechnicianRequestDto {

    @NotNull(message = "User ID is required")
    @Positive(message = "User ID must be greater than 0")
    private int userId;

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
