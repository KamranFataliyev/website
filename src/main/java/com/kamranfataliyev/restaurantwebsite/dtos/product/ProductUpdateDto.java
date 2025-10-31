package com.kamranfataliyev.restaurantwebsite.dtos.product;

import com.kamranfataliyev.restaurantwebsite.models.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductUpdateDto {
    private String imageUrl;
    private String name;
    private String description;
    private Long price;
    private Category category;
}
