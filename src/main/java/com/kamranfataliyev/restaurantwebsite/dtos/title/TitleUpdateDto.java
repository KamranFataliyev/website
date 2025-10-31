package com.kamranfataliyev.restaurantwebsite.dtos.title;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TitleUpdateDto {
    private String name;
    private String description;
    private String buttonText;

}
