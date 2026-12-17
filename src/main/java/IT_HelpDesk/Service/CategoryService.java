package IT_HelpDesk.Service;

import IT_HelpDesk.DTO.CategoryRequestDto;
import IT_HelpDesk.DTO.CategoryResponseDto;
import IT_HelpDesk.DTO.CategoryUpdateDto;
import IT_HelpDesk.Entity.Category;
import IT_HelpDesk.ExceptionHandling.CategoryAlreadyExistsException;
import IT_HelpDesk.ExceptionHandling.CategoryNotFoundException;
import IT_HelpDesk.Respository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    //create category  //prevent duplicate categories even when users enter different uppercase/lowercase letters or extra spaces.
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
         //check category name already exists , if exists throw exception
        String categoryName = categoryRequestDto.getCategoryName().trim(); // incoming name cut the extra space start to end

        if(categoryRepository.existsByCategoryNameIgnoreCase(categoryName)){
            throw new CategoryAlreadyExistsException();
        }

        categoryRequestDto.setCategoryName(categoryName);

        Category category= mapToCategoryEntity(categoryRequestDto);
        return mapToCategoryResponse(categoryRepository.save(category));
    }

    // get all category
    public List<CategoryResponseDto> getAllCategories() {
        List<Category> allCategories= categoryRepository.findAll();
        return allCategories.stream().map(this::mapToCategoryResponse).toList();
    }

    // get by category Id
    public CategoryResponseDto getByCategoryId(int categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(()-> new CategoryNotFoundException(categoryId));
        return mapToCategoryResponse(category);
    }

  // de-active category by id
    public String deactiveCategory(int categoryId) {
        Category category =  categoryRepository.findById(categoryId).orElseThrow(()-> new CategoryNotFoundException(categoryId));
         if(!category.isActive()){
             return "Category is already Deactivated";
         }else{
             category.setActive(false);
             categoryRepository.save(category);
             return "category De-active";
         }
    }

  // get by active true
    public List<CategoryResponseDto> findByActiveTrue() {
        List<Category> activeTrue= categoryRepository.findByActiveTrue();
        return activeTrue.stream().map(this::mapToCategoryResponse).toList();
    }

    // get by active false
    public List<CategoryResponseDto> findByActiveFalse() {
        List<Category> activeFalse= categoryRepository.findByActiveFalse();
        return activeFalse.stream().map(this::mapToCategoryResponse).toList();
    }


//    // category update by id
//    public CategoryResponseDto updateCategory(int id, CategoryUpdateDto categoryUpdate) {
//        Category category = categoryRepository.findById(id).orElseThrow(()-> new CategoryNotFoundException(id));
//         category.setCategoryName(categoryUpdate.getCategoryName());
//         category.setCategoryDescription(categoryUpdate.getCategoryDescription());
//         category.setCreatedDate(LocalDateTime.now());
//        return mapToCategoryResponse(categoryRepository.save(category));
//    }

    // map to categoryEntity
    public Category mapToCategoryEntity(CategoryRequestDto categoryRequest) {
        Category category = new Category();
        category.setCategoryName(categoryRequest.getCategoryName());
        category.setCategoryDescription(categoryRequest.getCategoryDescription());
        category.setCreatedDate(LocalDateTime.now());
        category.setActive(true);
        return category;
    }


    // map to category response
    public CategoryResponseDto mapToCategoryResponse(Category category) {
        CategoryResponseDto categoryResponseDto = new CategoryResponseDto();
        categoryResponseDto.setCategoryId(category.getCategoryId());
        categoryResponseDto.setCategoryName(category.getCategoryName());
        categoryResponseDto.setCategoryDescription(category.getCategoryDescription());
        categoryResponseDto.setCreatedDate(category.getCreatedDate());
        categoryResponseDto.setActive(category.isActive());
        return categoryResponseDto;
    }
}
