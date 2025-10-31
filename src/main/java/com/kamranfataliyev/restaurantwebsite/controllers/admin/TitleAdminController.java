package com.kamranfataliyev.restaurantwebsite.controllers.admin;

import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleUpdateDto;
import com.kamranfataliyev.restaurantwebsite.services.TitleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class TitleAdminController {

    private final TitleService titleService;

    public TitleAdminController(TitleService titleService) {
        this.titleService = titleService;
    }

    @GetMapping("/admin/title")
    public String index(Model model){
        List<TitleAdminDto> titleAdminDtos = titleService.getAdminTitle();
        model.addAttribute("titles", titleAdminDtos);
        return "admin/title/index";
    }

    @GetMapping("/admin/title/create")
    public String create(){
        return "admin/title/create";
    }

    @PostMapping("/admin/title/create")
    public String create(TitleCreateDto titleCreateDto){
        titleService.createTitle(titleCreateDto);
        return "redirect:/admin/title";
    }

    @GetMapping("/admin/title/edit/{id}")
    public String update(@PathVariable Long id , Model model){
        TitleUpdateDto titleUpdateDto = titleService.getUpdateTitle(id);
        model.addAttribute("title",titleUpdateDto);
        return "admin/title/update";
    }

    @PostMapping("/admin/title/edit/{id}")
    public String update(@PathVariable Long id,TitleUpdateDto titleUpdateDto){
        TitleUpdateDto titleUpdateDto1 = titleService.updateTitle(id,titleUpdateDto);
        return "redirect:/admin/title";
    }

}
