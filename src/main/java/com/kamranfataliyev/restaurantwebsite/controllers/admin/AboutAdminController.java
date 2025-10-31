package com.kamranfataliyev.restaurantwebsite.controllers.admin;

import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutUpdateDto;
import com.kamranfataliyev.restaurantwebsite.services.AboutService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class AboutAdminController {

    private final AboutService aboutService;

    public AboutAdminController(AboutService aboutService) {
        this.aboutService = aboutService;
    }

    @GetMapping("/admin/about")
    public String index(Model model){
        List<AboutAdminDto>aboutAdminDtoList = aboutService.getAdminAbout();
        model.addAttribute("abouts", aboutAdminDtoList);
        return "admin/about/index";
    }


    @GetMapping("/admin/about/edit/{id}")
    public String update(@PathVariable Long id,Model model){
        AboutUpdateDto aboutUpdateDto = aboutService.getUpdateAbout(id);
        model.addAttribute("about", aboutUpdateDto);
        return "admin/about/update";
    }

    @PostMapping("/admin/about/edit/{id}")
    public String update(@PathVariable Long id,AboutUpdateDto aboutUpdateDto){
        AboutUpdateDto aboutUpdate = aboutService.updateAbout(id,aboutUpdateDto);
        return "redirect:/admin/about";
    }


}
