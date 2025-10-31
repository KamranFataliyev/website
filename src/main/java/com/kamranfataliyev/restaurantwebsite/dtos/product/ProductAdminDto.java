package com.kamranfataliyev.restaurantwebsite.dtos.product;

import com.kamranfataliyev.restaurantwebsite.models.Category;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductAdminDto {
    private Long id;
    private String imageUrl;
    private String name;
    private String description;
    private Long price;
    private Category category;
}
