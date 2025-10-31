package com.kamranfataliyev.restaurantwebsite.dtos.about;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AboutAdminDto {
    private Long id;
    private String name;
    private String description;
}
