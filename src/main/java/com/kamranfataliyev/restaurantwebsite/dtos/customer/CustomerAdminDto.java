package com.kamranfataliyev.restaurantwebsite.dtos.customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerAdminDto {
    private Long id;
    private String imageUrl;
    private String description;
    private String profession;
    private String name;
}
