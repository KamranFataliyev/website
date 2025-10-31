package com.kamranfataliyev.restaurantwebsite.services;

import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.About;

import java.util.List;

public interface AboutService {
    List<About> getAllAbouts();

    List<AboutAdminDto> getAdminAbout();


    AboutUpdateDto getUpdateAbout(Long id);

    AboutUpdateDto updateAbout(Long id, AboutUpdateDto aboutUpdateDto);

}
