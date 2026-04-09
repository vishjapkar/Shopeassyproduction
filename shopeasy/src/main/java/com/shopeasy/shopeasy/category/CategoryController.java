package com.shopeasy.shopeasy.category;


import com.shopeasy.shopeasy.category.dto.CategoryRequest;
import com.shopeasy.shopeasy.category.dto.CategoryResponse;
import com.shopeasy.shopeasy.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    // POST /api/categories
    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> create(
            @Valid @RequestBody CategoryRequest request) {

        CategoryResponse response =
                categoryService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Category created successfully",
                        response));
    }

    // GET /api/categories
    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponse>>>
    getAll() {

        List<CategoryResponse> response =
                categoryService.getAll();

        return ResponseEntity.ok(
                ApiResponse.success(response));
    }

    // GET /api/categories/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>>
    getById(@PathVariable Long id) {

        CategoryResponse response =
                categoryService.getById(id);

        return ResponseEntity.ok(
                ApiResponse.success(response));
    }

    // PUT /api/categories/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequest request) {

        CategoryResponse response =
                categoryService.update(id, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Category updated successfully",
                        response));
    }

    // DELETE /api/categories/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id) {

        categoryService.delete(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Category deleted successfully",
                        null));
    }
}
