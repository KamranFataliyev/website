package com.kamranfataliyev.restaurantwebsite.services;

import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.Campaign;
import com.kamranfataliyev.restaurantwebsite.models.Product;

import java.util.List;

public interface CampaignService {

    List<Campaign> getAllCampaigns();

    List<CampaignAdminDto> getAdminCampaign();

    void createCampaing(CampaignCreateDto campaingCreateDto);

    CampaignUpdateDto getUpdateCampaign(Long id);

    CampaignUpdateDto updateCampaign(Long id, CampaignUpdateDto campaignUpdateDto);

    void removeCampaign(Long id);
}
