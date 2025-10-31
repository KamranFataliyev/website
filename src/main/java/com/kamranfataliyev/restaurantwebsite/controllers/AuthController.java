package com.kamranfataliyev.restaurantwebsite.controllers;

import com.kamranfataliyev.restaurantwebsite.dtos.user.RegisterDto;
import com.kamranfataliyev.restaurantwebsite.services.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login(){
        return "login.html";
    }

    @GetMapping("/register")
    public String register(Model model){
        model.addAttribute("registerDto" , new RegisterDto());
        return "register.html";
    }

    @PostMapping("/register")
    public String register(@Valid RegisterDto registerDto, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            return "register.html";
        }
        boolean user = userService.registerUser(registerDto);

        return "redirect:/login";
    }




}
