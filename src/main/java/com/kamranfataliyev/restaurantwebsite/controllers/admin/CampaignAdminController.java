package com.kamranfataliyev.restaurantwebsite.controllers.admin;

import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignUpdateDto;
import com.kamranfataliyev.restaurantwebsite.services.CampaignService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CampaignAdminController {

    private final CampaignService campaignService;

    public CampaignAdminController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @GetMapping("/admin/campaign")
    public String index(Model model){
        List<CampaignAdminDto> campaingAdminDtos = campaignService.getAdminCampaign();
        model.addAttribute("campaigns", campaingAdminDtos);
        return "admin/campaign/index";
    }

    @GetMapping("/admin/campaign/create")
    public String create(){
        return "/admin/campaign/create";
    }

    @PostMapping("/admin/campaign/create")
    public String create(CampaignCreateDto campaingCreateDto){
        campaignService.createCampaing(campaingCreateDto);
        return "redirect:/admin/campaign";
    }

    @GetMapping("/admin/campaign/edit/{id}")
    public String update(@PathVariable Long id,Model model){
        CampaignUpdateDto campaignUpdateDto = campaignService.getUpdateCampaign(id);
        model.addAttribute("campaign", campaignUpdateDto);
        return "/admin/campaign/update";
    }

    @PostMapping("/admin/campaign/edit/{id}")
    public String update(@PathVariable Long id , CampaignUpdateDto campaignUpdateDto){
        CampaignUpdateDto campaignUpdateDto1 = campaignService.updateCampaign(id,campaignUpdateDto);
        return "redirect:/admin/campaign";
    }

    @GetMapping("/admin/campaign/remove/{id}")
    public String deleteCampaign(@PathVariable Long id){
        return "admin/campaign/remove";
    }

    @PostMapping("/admin/campaign/remove/{id}")
    public String removeCampaign(@PathVariable Long id){
        campaignService.removeCampaign(id);
        return "redirect:/admin/campaign";
    }

}
