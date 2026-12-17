package IT_HelpDesk.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryRequestDto {

    @NotBlank(message = "Please Enter Category Name")
    @Size(max = 100)
    private String categoryName;
    @NotBlank(message = "Please Specify Description")
    @Size(max = 100)
    private String categoryDescription;

    public CategoryRequestDto() {
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryDescription() {
        return categoryDescription;
    }

    public void setCategoryDescription(String categoryDescription) {
        this.categoryDescription = categoryDescription;
    }

}
