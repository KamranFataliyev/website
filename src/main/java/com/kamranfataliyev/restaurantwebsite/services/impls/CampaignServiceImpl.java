package com.kamranfataliyev.restaurantwebsite.services.impls;
import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.campaign.CampaignUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.Campaign;
import com.kamranfataliyev.restaurantwebsite.repositories.CampaignRepository;
import com.kamranfataliyev.restaurantwebsite.services.CampaignService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CampaignServiceImpl implements CampaignService {

    private final CampaignRepository campaignRepository;
    private final ModelMapper modelMapper;

    public CampaignServiceImpl(CampaignRepository campaignRepository, ModelMapper modelMapper) {
        this.campaignRepository = campaignRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }

    @Override
    public List<CampaignAdminDto> getAdminCampaign() {
        List<Campaign> findCampaign = campaignRepository.findAll();
        List<CampaignAdminDto> campaigns = findCampaign.stream().map(campaign -> modelMapper.map(campaign, CampaignAdminDto.class)).collect(Collectors.toList());
        return campaigns;
    }

    @Override
    public void createCampaing(CampaignCreateDto campaingCreateDto) {
        Campaign campaign = modelMapper.map(campaingCreateDto,Campaign.class);
        campaignRepository.save(campaign);
    }

    @Override
    public CampaignUpdateDto getUpdateCampaign(Long id) {
        Campaign findCampaign = campaignRepository.findById(id).orElseThrow();
        CampaignUpdateDto campaignUpdateDto = new CampaignUpdateDto(findCampaign.getName(),findCampaign.getImageUrl(), findCampaign.getPercent());
        return campaignUpdateDto;
    }

    @Override
    public CampaignUpdateDto updateCampaign(Long id, CampaignUpdateDto campaignUpdateDto) {
        Campaign findCampaign = campaignRepository.findById(id).orElseThrow();
        findCampaign.setName(campaignUpdateDto.getName());
        findCampaign.setImageUrl(campaignUpdateDto.getImageUrl());
        findCampaign.setPercent(campaignUpdateDto.getPercent());
        campaignRepository.save(findCampaign);
        return campaignUpdateDto;
    }

    @Override
    public void removeCampaign(Long id) {
        Campaign campaign = campaignRepository.findById(id).orElseThrow();
        campaignRepository.delete(campaign);
    }
}
