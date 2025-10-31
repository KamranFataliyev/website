package com.kamranfataliyev.restaurantwebsite.services;

import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.Title;

import java.util.List;

public interface TitleService {
    List<Title> getAllTitles();

    List<TitleAdminDto> getAdminTitle();

    void createTitle(TitleCreateDto titleCreateDto);

    TitleUpdateDto getUpdateTitle(Long id);

    TitleUpdateDto updateTitle(Long id, TitleUpdateDto titleUpdateDto);
}
