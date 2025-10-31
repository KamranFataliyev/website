package com.kamranfataliyev.restaurantwebsite.dtos.customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerUpdateDto {
    private String imageUrl;
    private String description;
    private String profession;
    private String name;
}
