package IT_HelpDesk.Controller;

import IT_HelpDesk.DTO.TechnicianRequestDto;
import IT_HelpDesk.DTO.TechnicianResponseDto;
import IT_HelpDesk.Service.TechnicianProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class TechnicianProfileController {

    private final TechnicianProfileService technicianProfileService;

    public TechnicianProfileController(TechnicianProfileService technicianProfileService) {
        this.technicianProfileService = technicianProfileService;
    }

    // Admin - Technician profile
    @PostMapping("/technician")
    public ResponseEntity<TechnicianResponseDto> createTechnicianProfile(@Valid @RequestBody TechnicianRequestDto technicianRequestDto) {
        TechnicianResponseDto response= technicianProfileService.createTechnicianProfile(technicianRequestDto);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/technician/{id}")
    public ResponseEntity<TechnicianResponseDto> getByTechnicianId(@PathVariable("id") int technicianId){
        TechnicianResponseDto response= technicianProfileService.getTechnicianProfile(technicianId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/technician")
    public ResponseEntity<List<TechnicianResponseDto>>  getAllTechnicians(){
        List<TechnicianResponseDto> response= technicianProfileService.getAllTechnicianProfiles();
        return ResponseEntity.ok(response);
    }


}
