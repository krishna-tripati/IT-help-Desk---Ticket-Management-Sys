package IT_HelpDesk.DTO;


import IT_HelpDesk.Enum.AvailabilityStatus;

public class TechnicianCategoryResponseDto {
    private int techCategoryId;

    private int technicianId;
    private String  technicianName;
    private int categoryId;
    private String  categoryName;
  //  private AvailabilityStatus technicianAvailabilityStatus;
   // private boolean categoryStatus;


    public TechnicianCategoryResponseDto() {
    }

    public int getTechCategoryId() {
        return techCategoryId;
    }

    public void setTechCategoryId(int techCategoryId) {
        this.techCategoryId = techCategoryId;
    }

    public int getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(int technicianId) {
        this.technicianId = technicianId;
    }

    public String getTechnicianName() {
        return technicianName;
    }

    public void setTechnicianName(String technicianName) {
        this.technicianName = technicianName;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
