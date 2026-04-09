package com.shopeasy.shopeasy.category;

import com.shopeasy.shopeasy.category.dto.CategoryRequest;
import com.shopeasy.shopeasy.category.dto.CategoryResponse;
import com.shopeasy.shopeasy.common.Exception.DuplicateResourceException;
import com.shopeasy.shopeasy.common.Exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    //create
    public CategoryResponse create(CategoryRequest request)
    {
     //check duplicate
     if(categoryRepository.existsByName(request.getName())){
         throw new DuplicateResourceException("Category already exists:"+request.getName()
         );
     }
  //build entity using builder
        Category category=Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

     //save to database
        Category saved=categoryRepository.save(category);

        //convert to dto and return
        return toResponse(saved);




    }

    public List<CategoryResponse>getAll(){
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    //get by id---------

    public CategoryResponse getById(Long id){
        Category category=findCategoryById(id);
        return toResponse(category);

    }

    //---update-----
    public CategoryResponse update(Long id,CategoryRequest request){

        Category category=findCategoryById(id);
        //use setter for update
        category.setName(request.getName());
        category.setDescription(request.getDescription());

        Category updated=categoryRepository.save(category);
        return toResponse(updated);


    }

    //----Delete----

    public void delete(Long id){
        findCategoryById(id);
        categoryRepository.deleteById(id);

    }

    // private helpers-----------
    private Category findCategoryById(Long id){
        return categoryRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Category not found with id: "+id)
        );

    }

    private CategoryResponse toResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .createdAt(category.getCreatedAt())
                .build();
    }


}
