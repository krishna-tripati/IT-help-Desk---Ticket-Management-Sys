package IT_HelpDesk.Controller;

import IT_HelpDesk.DTO.CategoryRequestDto;
import IT_HelpDesk.DTO.CategoryResponseDto;
import IT_HelpDesk.Service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // Admin - Category

    @PostMapping("/category")
    public ResponseEntity<CategoryResponseDto> createCategory(@Valid @RequestBody CategoryRequestDto categoryRequestDto) {
        CategoryResponseDto categoryResponse = categoryService.createCategory(categoryRequestDto);
        return ResponseEntity.ok(categoryResponse);
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<CategoryResponseDto> getByCategoryId(@PathVariable ("id") int categoryId){
        CategoryResponseDto categoryResponse = categoryService.getByCategoryId(categoryId);
        return ResponseEntity.ok(categoryResponse);
    }

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryResponseDto>> getAllCategories(){
        List<CategoryResponseDto> categoryResponse= categoryService.getAllCategories();
        return ResponseEntity.ok(categoryResponse);
    }

    @PutMapping("/category/deactive/{id}")
    public ResponseEntity<String> deActiveCategoryById(@PathVariable ("id") int categoryId){
        String msg= categoryService.deactiveCategory(categoryId);
        return ResponseEntity.ok(msg);
    }

    @GetMapping("/categories/active")
    public ResponseEntity<List<CategoryResponseDto>> getAllActiveCategories(){
        List<CategoryResponseDto> activeCategory= categoryService.findByActiveTrue();
        return ResponseEntity.ok(activeCategory);
    }

    @GetMapping("/categories/deactive")
    public ResponseEntity<List<CategoryResponseDto>> getAllDeactivatedCategories(){
        List<CategoryResponseDto> deactiveCategory= categoryService.findByActiveFalse();
        return ResponseEntity.ok(deactiveCategory);
    }



}
