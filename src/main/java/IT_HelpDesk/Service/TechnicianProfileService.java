package IT_HelpDesk.Service;

import IT_HelpDesk.DTO.TechnicianRequestDto;
import IT_HelpDesk.DTO.TechnicianResponseDto;
import IT_HelpDesk.Entity.TechnicianProfile;
import IT_HelpDesk.Entity.User;
import IT_HelpDesk.Enum.AvailabilityStatus;
import IT_HelpDesk.Enum.UserRole;
import IT_HelpDesk.ExceptionHandling.TechnicianAlreadyExistsException;
import IT_HelpDesk.ExceptionHandling.TechnicianNotExistsException;
import IT_HelpDesk.ExceptionHandling.UserNotFoundException;
import IT_HelpDesk.ExceptionHandling.UserRoleNotEmployeeException;
import IT_HelpDesk.Respository.TechnicianProfileRepository;
import IT_HelpDesk.Respository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TechnicianProfileService {

    private final TechnicianProfileRepository technicianProfileRepository;
    private final UserRepository userRepository;


    public TechnicianProfileService(TechnicianProfileRepository technicianProfileRepository, UserRepository userRepository) {
        this.technicianProfileRepository = technicianProfileRepository;
        this.userRepository = userRepository;
    }

      // create technical profile
    @Transactional
    public TechnicianResponseDto createTechnicianProfile(TechnicianRequestDto technicianRequest) {
          // check user exist or not
        User user = userRepository.findById(technicianRequest.getUserId()).orElseThrow(()-> new UserNotFoundException(technicianRequest.getUserId()));
          // check user has already technician profile
               if(technicianProfileRepository.existsByUser_UserId(technicianRequest.getUserId())){
                   throw new TechnicianAlreadyExistsException();
               }

          // only allow Employee roles users
           if(user.getUserRole()!= UserRole.EMPLOYEE){
               throw new UserRoleNotEmployeeException();
           }

           // change user role Employee to Technican
           user.setUserRole(UserRole.TECHNICIAN);

         TechnicianProfile profile= mapToTechnicianProfile(user);
            return  mapToTechnicianResponse(technicianProfileRepository.save(profile));
    }

    // get all technician
    public List<TechnicianResponseDto> getAllTechnicianProfiles() {
        List<TechnicianProfile> technicianProfiles = technicianProfileRepository.findAll();
       return technicianProfiles.stream().map(this::mapToTechnicianResponse).toList();
    }

    // get technician by Id
    public TechnicianResponseDto getTechnicianProfile(int technicianId) {
        TechnicianProfile profile=technicianProfileRepository.findById(technicianId).orElseThrow(()-> new TechnicianNotExistsException(technicianId));
        return mapToTechnicianResponse(profile);
    }

    // map to entity
    public TechnicianProfile mapToTechnicianProfile(User user) {
        TechnicianProfile profile = new TechnicianProfile();
        profile.setUser(user);
        profile.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        profile.setCreatedDate(LocalDateTime.now());
        return profile;
    }

    // map to dto
    public TechnicianResponseDto mapToTechnicianResponse(TechnicianProfile profile) {
        TechnicianResponseDto response = new TechnicianResponseDto();
         response.setTechnicianId(profile.getTechnicianId());
        response.setUserId(profile.getUser().getUserId());
        response.setUserFirstName(profile.getUser().getUserFirstName());
        response.setUserLastName(profile.getUser().getUserLastName());
        response.setUserEmail(profile.getUser().getUserEmail());
         response.setAvailabilityStatus(profile.getAvailabilityStatus());
         response.setCreatedDate(profile.getCreatedDate());
         return response;
    }


}
