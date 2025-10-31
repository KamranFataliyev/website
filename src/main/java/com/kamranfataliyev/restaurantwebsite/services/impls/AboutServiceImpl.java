package com.kamranfataliyev.restaurantwebsite.services.impls;

import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.About;
import com.kamranfataliyev.restaurantwebsite.repositories.AboutRepository;
import com.kamranfataliyev.restaurantwebsite.services.AboutService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AboutServiceImpl implements AboutService {

    private final AboutRepository aboutRepository;
    private final ModelMapper modelMapper;

    public AboutServiceImpl(AboutRepository aboutRepository, ModelMapper modelMapper) {
        this.aboutRepository = aboutRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<About> getAllAbouts() {
        return aboutRepository.findAll();
    }

    @Override
    public List<AboutAdminDto> getAdminAbout() {
        List<About> findAbouts = aboutRepository.findAll();
        List<AboutAdminDto> abouts =findAbouts.stream().map(about -> modelMapper.map(about, AboutAdminDto.class)).collect(Collectors.toList());
        return abouts;
    }

    @Override
    public AboutUpdateDto getUpdateAbout(Long id) {
        About findAbouts = aboutRepository.findById(id).orElseThrow();
        AboutUpdateDto aboutUpdateDto = new AboutUpdateDto(findAbouts.getName(),findAbouts.getDescription());
        return aboutUpdateDto;
    }

    @Override
    public AboutUpdateDto updateAbout(Long id, AboutUpdateDto aboutUpdateDto) {
        About findAbouts = aboutRepository.findById(id).orElseThrow();
        findAbouts.setName(aboutUpdateDto.getName());
        findAbouts.setDescription(aboutUpdateDto.getDescription());
        aboutRepository.save(findAbouts);
        return aboutUpdateDto;
    }


}
