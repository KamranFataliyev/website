package com.kamranfataliyev.restaurantwebsite.services;

import com.kamranfataliyev.restaurantwebsite.dtos.user.RegisterDto;
import jakarta.validation.Valid;

public interface UserService {
    boolean registerUser(@Valid RegisterDto registerDto);
}
