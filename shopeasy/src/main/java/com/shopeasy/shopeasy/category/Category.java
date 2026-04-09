package com.shopeasy.shopeasy.category;
import com.shopeasy.shopeasy.common.entity.BaseEntity;
import com.shopeasy.shopeasy.Product.Product;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category extends BaseEntity {

    @Column(nullable = false,unique = true)
    private String name;

    private String description;

    @OneToMany(mappedBy ="category",
    cascade = CascadeType.ALL,fetch=FetchType.LAZY)
    private List<Product>products;

}
