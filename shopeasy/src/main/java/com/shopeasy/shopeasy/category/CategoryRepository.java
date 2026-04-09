package com.shopeasy.shopeasy.category;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category,Long>{

    Optional<Category>findByName(String name);

    //check if categories name already exists

    boolean existsByName(String name);

}
