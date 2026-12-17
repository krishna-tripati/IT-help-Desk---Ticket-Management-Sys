package IT_HelpDesk.Service;

import IT_HelpDesk.DTO.ProfileResponseDto;
import IT_HelpDesk.DTO.UpdateUserProfileDto;
import IT_HelpDesk.DTO.UserRequestDto;
import IT_HelpDesk.DTO.UserResponseDto;
import IT_HelpDesk.Entity.User;
import IT_HelpDesk.Enum.UserRole;
import IT_HelpDesk.ExceptionHandling.UserEmailNotExistsException;
import IT_HelpDesk.ExceptionHandling.UserNotFoundException;
import IT_HelpDesk.Respository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // user- new user Registration
    public UserResponseDto userRegistration(UserRequestDto userRequestDto) {
        User user =mapToUserEntity(userRequestDto);
        User userSaved= userRepository.save(user);
        return mapToUserResponse(userSaved);
    }

   //user - update user profile
    @Transactional
    public UserResponseDto updateProfile(UpdateUserProfileDto updateProfile, String email){
        User user= userRepository.findByUserEmail(email).orElseThrow(()-> new UserEmailNotExistsException(email));

        user.setUserFirstName(updateProfile.getUserFirstName());
        user.setUserLastName(updateProfile.getUserLastName());
        user.setUserPhoneNo(updateProfile.getUserPhoneNo());
        user.setUserPassword(updateProfile.getUserPassword());
         userRepository.save(user);

       return  mapToUserResponse(user);
    }


    // user - view user profile
    public ProfileResponseDto myProfile(String userEmail){

        User user= userRepository.findByUserEmail(userEmail).orElseThrow(()-> new UserEmailNotExistsException(userEmail));

        ProfileResponseDto profile = new ProfileResponseDto();
        profile.setUserId(user.getUserId());
        profile.setUserFirstName(user.getUserFirstName());
        profile.setUserLastName(user.getUserLastName());
        profile.setUserEmail(user.getUserEmail());
        profile.setUserPhoneNo(user.getUserPhoneNo());
        profile.setUserRole(user.getUserRole());

        return profile;
    }

    // Admin -user get by ID
    public UserResponseDto getByUserId(int userId){
        User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException(userId));
        return mapToUserResponse(user);
    }

    // Admin - all user list
    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users.stream().map(this::mapToUserResponse).toList();
    }

    //Admin - delete user by Id
    public String deleteUserById(int userId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException(userId));
        userRepository.delete(user);
        return "User has been deleted";
    }

    // mapToUserEntity
    public User mapToUserEntity(UserRequestDto userRequestDto) {
        User user = new User();
        user.setUserFirstName(userRequestDto.getUserFirstName());
        user.setUserLastName(userRequestDto.getUserLastName());
        user.setUserEmail(userRequestDto.getUserEmail());
        user.setUserPassword(passwordEncoder.encode(userRequestDto.getUserPassword()));
        user.setUserPhoneNo(userRequestDto.getUserPhoneNo());
        user.setUserRole(UserRole.EMPLOYEE);
        return user;
    }

    //map to User Response dto
    public UserResponseDto mapToUserResponse(User user){
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setUserId(user.getUserId());
        responseDto.setUserFirstName(user.getUserFirstName());
        responseDto.setUserLastName(user.getUserLastName());
        responseDto.setUserEmail(user.getUserEmail());
        responseDto.setUserPhoneNo(user.getUserPhoneNo());
        responseDto.setUserRole(user.getUserRole());
        return responseDto;
    }
}
