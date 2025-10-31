package com.kamranfataliyev.restaurantwebsite.dtos.about;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AboutUpdateDto {
    private String name;
    private String description;
}
