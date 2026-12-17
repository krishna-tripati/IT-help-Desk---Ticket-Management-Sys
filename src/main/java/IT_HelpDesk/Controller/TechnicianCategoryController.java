package IT_HelpDesk.Controller;


import IT_HelpDesk.DTO.TechnicianCategoryRequestDto;
import IT_HelpDesk.DTO.TechnicianCategoryResponseDto;
import IT_HelpDesk.Service.TechnicianCategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/techniciancategory")
public class TechnicianCategoryController {

    private final TechnicianCategoryService technicianCategoryService;

    public TechnicianCategoryController(TechnicianCategoryService technicianCategoryService) {
        this.technicianCategoryService = technicianCategoryService;
    }

    @PostMapping("/assign")
    public ResponseEntity<TechnicianCategoryResponseDto> assignCategory(@Valid @RequestBody
                                                 TechnicianCategoryRequestDto technicianCategoryRequestDto) {
        TechnicianCategoryResponseDto response= technicianCategoryService.assignCategory(technicianCategoryRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/list")
    public ResponseEntity<List<TechnicianCategoryResponseDto>> getTechnicianCategories() {
        List<TechnicianCategoryResponseDto> response= technicianCategoryService.getTechnicianCategories();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
