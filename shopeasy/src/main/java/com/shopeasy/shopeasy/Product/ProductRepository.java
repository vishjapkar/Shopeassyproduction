package com.shopeasy.shopeasy.Product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {

    //get all product with the pagination
    Page<Product> findAll(Pageable pageable);

    //get product by category
    List<Product> findByCategoryId(Long categoryId);
    //search product by name(case insensitive)

    List<Product>findByNameContainingIgnoreCase(String name);


}
