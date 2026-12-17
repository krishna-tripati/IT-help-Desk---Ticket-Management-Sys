package IT_HelpDesk.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserRequestDto {

    @NotBlank(message = "Please Enter User First Name")
    private String userFirstName;
    @NotBlank(message = "Please Enter User Last Name")
    private String userLastName;
    @NotBlank(message = "Email is required")
    @Email(message = "Please Provide Correct Email Address ")
    private String userEmail;
    @NotBlank(message = "Please Enter Phone Number")
    @Pattern(regexp = "^\\d{10}$", message = "Phone number must be exactly 10 digits")
    private String userPhoneNo;
    @NotBlank(message = "Please Enter Password")
    @Size(min = 4, message = "Password must be at least 4 characters long")
    private String userPassword;

    public UserRequestDto() {
    }

    public String getUserFirstName() {
        return userFirstName;
    }

    public void setUserFirstName(String userFirstName) {
        this.userFirstName = userFirstName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public void setUserLastName(String userLastName) {
        this.userLastName = userLastName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPhoneNo() {
        return userPhoneNo;
    }

    public void setUserPhoneNo(String userPhoneNo) {
        this.userPhoneNo = userPhoneNo;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;

    }
}

