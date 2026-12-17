package IT_HelpDesk.Service;

import IT_HelpDesk.DTO.TechnicianCategoryRequestDto;
import IT_HelpDesk.DTO.TechnicianCategoryResponseDto;
import IT_HelpDesk.Entity.Category;
import IT_HelpDesk.Entity.TechnicianCategory;
import IT_HelpDesk.Entity.TechnicianProfile;
import IT_HelpDesk.ExceptionHandling.CategoryAlreadyMappedToTechnician;
import IT_HelpDesk.ExceptionHandling.CategoryDeactiveException;
import IT_HelpDesk.ExceptionHandling.CategoryNotFoundException;
import IT_HelpDesk.ExceptionHandling.TechnicianNotExistsException;
import IT_HelpDesk.Respository.CategoryRepository;
import IT_HelpDesk.Respository.TechnicianCategoryRepository;
import IT_HelpDesk.Respository.TechnicianProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TechnicianCategoryService {

    private final TechnicianCategoryRepository techCategoryRepository;
    private final TechnicianProfileRepository techProfileRepository;
    private final CategoryRepository categoryRepository;

    public TechnicianCategoryService(TechnicianCategoryRepository techCategoryRepository, TechnicianProfileRepository techProfileRepository, CategoryRepository categoryRepository) {
        this.techCategoryRepository = techCategoryRepository;
        this.techProfileRepository = techProfileRepository;
        this.categoryRepository = categoryRepository;
    }


    // assign category to Technician

   public TechnicianCategoryResponseDto assignCategory(TechnicianCategoryRequestDto techCategoryRequestDto) {
         // check Technician exists or not
        TechnicianProfile profile= techProfileRepository.findById(techCategoryRequestDto.getTechnicianId())
                .orElseThrow(()-> new  TechnicianNotExistsException(techCategoryRequestDto.getTechnicianId()));

        // check Category Exists or not
        Category category = categoryRepository.findById(techCategoryRequestDto.getCategoryId())
                .orElseThrow(()-> new CategoryNotFoundException(techCategoryRequestDto.getCategoryId()));

        //check category is active
       if(!category.isActive()){
           throw new CategoryDeactiveException(category.getCategoryId());
       }

       //check duplicate mapping
       boolean alreadyMapped = techCategoryRepository.existsByTechnicianProfile_TechnicianIdAndCategory_CategoryId(
                                                          profile.getTechnicianId(), category.getCategoryId());

        if(alreadyMapped){
            throw new CategoryAlreadyMappedToTechnician(category.getCategoryName());
        }

        // saving data and returns
        TechnicianCategory technicianCategory = mapToTechnicianCategory(profile, category);
        return mapToTechnicianCategoryResponse(techCategoryRepository.save(technicianCategory));
   }

     public TechnicianCategory mapToTechnicianCategory(TechnicianProfile profile, Category category){
         TechnicianCategory technicianCategory = new TechnicianCategory();
         technicianCategory.setCategory(category);
         technicianCategory.setTechnicianProfile(profile);
         return technicianCategory;
     }

     public TechnicianCategoryResponseDto mapToTechnicianCategoryResponse(TechnicianCategory technicianCategory){
        TechnicianCategoryResponseDto responseDto = new TechnicianCategoryResponseDto();
        responseDto.setTechCategoryId(technicianCategory.getTechCategoryId());
        responseDto.setTechnicianId(technicianCategory.getTechnicianProfile().getTechnicianId());
        responseDto.setTechnicianName(technicianCategory.getTechnicianProfile().getUser().getUserFirstName());
        responseDto.setCategoryId(technicianCategory.getCategory().getCategoryId());
        responseDto.setCategoryName(technicianCategory.getCategory().getCategoryName());
        return responseDto;
     }

     // get all Technician Category

    public List<TechnicianCategoryResponseDto> getTechnicianCategories(){
        List<TechnicianCategory> technicianCategories = techCategoryRepository.findAll();
        return technicianCategories.stream().map(this::mapToTechnicianCategoryResponse).toList();

    }


}
