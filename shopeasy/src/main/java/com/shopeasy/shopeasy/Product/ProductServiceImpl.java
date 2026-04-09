package com.shopeasy.shopeasy.Product;

import com.shopeasy.shopeasy.Product.dto.ProductRequestdto;
import com.shopeasy.shopeasy.Product.dto.ProductResponsedto;
import com.shopeasy.shopeasy.category.Category;
import com.shopeasy.shopeasy.category.CategoryRepository;
import com.shopeasy.shopeasy.common.Exception.ResourceNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements  ProductService{

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public ProductResponsedto createProduct(ProductRequestdto request){

        //validate the category exists
        Category category=categoryRepository.findById(request.getCategoryId()).
                orElseThrow(() -> new ResourceNotFoundException("Category not found:"+request.getCategoryId()));


        Product product=Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(category)
                .build();
        return toDTO (productRepository.save(product));

    }

    @Override
    @Transactional(readOnly=true)
    public ProductResponsedto getProductById(Long id){
        return toDTO(findById(id));
    }

    @Override
    @Transactional(readOnly= true)
    public List<ProductResponsedto> getAllProducts(){
        return productRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly=true)
    public List<ProductResponsedto>getProductsByCategory(Long categoryId){
        if(!categoryRepository.existsById(categoryId)){
            throw new ResourceNotFoundException("Category not found:"+categoryId);
        }
        return productRepository.findByCategoryId(categoryId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

    }

    @Override
    @Transactional
    public ProductResponsedto updateProduct(Long id, ProductRequestdto request){
        Product product=findById(id);
        if (request.getName() != null)        product.setName(request.getName());
        if (request.getDescription() != null) product.setDescription(request.getDescription());
        if (request.getPrice() != null)       product.setPrice(request.getPrice());
        if (request.getStock() != null)       product.setStock(request.getStock());

        // @Transactional auto-saves — no save() needed
        return toDTO(product);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id){
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found: " + id);
        }
        productRepository.deleteById(id);
    }

    //private helpers

    private Product findById(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: "+id));

    }

    //toDto lives here at the bottom of serviceImpl
    private ProductResponsedto toDTO(Product p){
        return ProductResponsedto.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .stock(p.getStock())
                .categoryName(p.getCategory().getName())
                .build();


    }






}
