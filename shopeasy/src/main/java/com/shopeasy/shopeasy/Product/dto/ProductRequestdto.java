package com.shopeasy.shopeasy.Product.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequestdto {

    @NotBlank(message = "Product name is required")
    @Size(min = 2,max=100,message = "Name must be between 2 and 100 characters")
    private String name;

    @Size(max=1000,message = "Description cannot exceed 1000 charachters")
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value="0.0",inclusive = false,message = "price must be greter than 0")
    private BigDecimal price;

    @NotNull(message = "Stock is required")
    @Min(value=0,message = "stock can not negative")
    private Integer stock;

    @NotNull(message = "Category id is required")
    private Long categoryId;

}
