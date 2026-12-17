package IT_HelpDesk.Entity;

import jakarta.persistence.*;


@Entity
//unique constraint so the same technician cannot be mapped to the same category twice:
@Table(uniqueConstraints = @UniqueConstraint(
        columnNames = {"technicianId","categoryId"}
))

public class TechnicianCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int techCategoryId;

    @ManyToOne
    @JoinColumn(name = "technicianId")
    private TechnicianProfile technicianProfile;

    @ManyToOne
    @JoinColumn(name = "categoryId")
    private Category category;

    public TechnicianCategory() {
    }

    public int getTechCategoryId() {
        return techCategoryId;
    }

    public void setTechCategoryId(int techCategoryId) {
        this.techCategoryId = techCategoryId;
    }

    public TechnicianProfile getTechnicianProfile() {
        return technicianProfile;
    }

    public void setTechnicianProfile(TechnicianProfile technicianProfile) {
        this.technicianProfile = technicianProfile;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }


}
