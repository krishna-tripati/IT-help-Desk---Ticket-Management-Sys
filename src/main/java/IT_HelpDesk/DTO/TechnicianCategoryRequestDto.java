package IT_HelpDesk.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TechnicianCategoryRequestDto {

    @NotNull(message = "Technician  ID is required")
@Positive(message = "Enter Technician Id Greater than zero")
private int technicianId;
    @NotNull(message = "Category ID is required")
@Positive(message = "Enter Category Id Greater than zero")
private int categoryId;

    public TechnicianCategoryRequestDto() {
    }

    public int getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(int technicianId) {
        this.technicianId = technicianId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
}
