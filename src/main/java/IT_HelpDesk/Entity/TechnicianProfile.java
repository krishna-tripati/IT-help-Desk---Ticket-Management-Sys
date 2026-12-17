package IT_HelpDesk.Entity;

import IT_HelpDesk.Enum.AvailabilityStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class TechnicianProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int technicianId;

    @OneToOne
    @JoinColumn(name = "userId", unique = true ,  nullable = false)
    private User user;
    @Enumerated(EnumType.STRING)
    private AvailabilityStatus availabilityStatus;
    private LocalDateTime createdDate;

    public TechnicianProfile() {
    }

    public int getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(int technicianId) {
        this.technicianId = technicianId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public AvailabilityStatus getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}
