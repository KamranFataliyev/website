package com.kamranfataliyev.restaurantwebsite.controllers;

import com.kamranfataliyev.restaurantwebsite.models.About;
import com.kamranfataliyev.restaurantwebsite.services.AboutService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AboutController {

    private final AboutService aboutService;

    public AboutController(AboutService aboutService) {
        this.aboutService = aboutService;
    }

    @GetMapping("/about")
    public String about(Model model){
        List<About> abouts = aboutService.getAllAbouts();
        model.addAttribute("abouts", abouts);
        return "about";
    }
}
