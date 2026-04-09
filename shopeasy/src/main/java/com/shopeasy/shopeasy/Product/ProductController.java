package com.shopeasy.shopeasy.Product;

import com.shopeasy.shopeasy.Product.dto.ProductRequestdto;
import com.shopeasy.shopeasy.Product.dto.ProductResponsedto;
import com.shopeasy.shopeasy.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    // create
 @PostMapping
    public ResponseEntity<ApiResponse<ProductResponsedto>> createProduct(@Valid @RequestBody ProductRequestdto request){

     ProductResponsedto data=productService.createProduct(request);
     return ResponseEntity
             .status(HttpStatus.CREATED)
             .body(ApiResponse.success("Product created suceessfuly",data));

 }

 //Get By Id

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponsedto>>getProductById(@PathVariable Long id){
     ProductResponsedto data=productService.getProductById(id);
     return ResponseEntity
             .ok(ApiResponse.success("Product Fetched sucessfuly",data));
    }

    // Get All
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponsedto>>> getAllProducts() {

        List<ProductResponsedto> data = productService.getAllProducts();
        return ResponseEntity
                .ok(ApiResponse.success("All products fetched successfully", data));
    }

    //Get By Category
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse<List<ProductResponsedto>>> getProductsByCategory(
            @PathVariable Long categoryId) {

        List<ProductResponsedto> data = productService.getProductsByCategory(categoryId);
        return ResponseEntity
                .ok(ApiResponse.success("Products fetched by category successfully", data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponsedto>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestdto request) {

        ProductResponsedto data = productService.updateProduct(id, request);
        return ResponseEntity
                .ok(ApiResponse.success("Product updated successfully", data));
    }


    // ─── DELETE ───────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);
        return ResponseEntity
                .ok(ApiResponse.success("Product deleted successfully", null));
    }




}
