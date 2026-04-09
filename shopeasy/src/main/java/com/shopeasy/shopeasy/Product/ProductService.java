package com.shopeasy.shopeasy.Product;

import com.shopeasy.shopeasy.Product.dto.ProductRequestdto;
import com.shopeasy.shopeasy.Product.dto.ProductResponsedto;

import java.util.List;

public interface ProductService {
    ProductResponsedto createProduct(ProductRequestdto request);

    ProductResponsedto getProductById(Long id);

    List<ProductResponsedto> getAllProducts();

    List<ProductResponsedto>getProductsByCategory(Long categoryId);

    ProductResponsedto updateProduct(Long id, ProductRequestdto request);

    void deleteProduct(Long id); //no Dto needed - just returns nothing



}
