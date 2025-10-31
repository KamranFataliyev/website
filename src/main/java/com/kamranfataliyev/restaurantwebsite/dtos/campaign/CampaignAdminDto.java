package com.kamranfataliyev.restaurantwebsite.dtos.campaign;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CampaignAdminDto {
    private Long id;
    private String name;
    private String imageUrl;
    private Long percent;
}
