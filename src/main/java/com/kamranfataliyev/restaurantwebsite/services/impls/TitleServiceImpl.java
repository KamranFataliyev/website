package com.kamranfataliyev.restaurantwebsite.services.impls;
import com.kamranfataliyev.restaurantwebsite.dtos.about.AboutAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.title.TitleUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.About;
import com.kamranfataliyev.restaurantwebsite.models.Title;
import com.kamranfataliyev.restaurantwebsite.repositories.TitleRepository;
import com.kamranfataliyev.restaurantwebsite.services.TitleService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TitleServiceImpl implements TitleService {

    private final TitleRepository titleRepository;
    private final ModelMapper modelMapper;

    public TitleServiceImpl(TitleRepository titleRepository, ModelMapper modelMapper) {
        this.titleRepository = titleRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<Title> getAllTitles() {
        return titleRepository.findAll();
    }

    @Override
    public List<TitleAdminDto> getAdminTitle() {
        List<Title> findTitles = titleRepository.findAll();
        List<TitleAdminDto> titles =findTitles.stream().map(title -> modelMapper.map(title, TitleAdminDto.class)).collect(Collectors.toList());
        return titles;
    }

    @Override
    public void createTitle(TitleCreateDto titleCreateDto) {
        Title title = modelMapper.map(titleCreateDto,Title.class);
        titleRepository.save(title);
    }

    @Override
    public TitleUpdateDto getUpdateTitle(Long id) {
        Title findTitle = titleRepository.findById(id).orElseThrow();
        TitleUpdateDto titleUpdateDto = new TitleUpdateDto(findTitle.getName(), findTitle.getDescription(), findTitle.getButtonText());
        return titleUpdateDto;
    }

    @Override
    public TitleUpdateDto updateTitle(Long id, TitleUpdateDto titleUpdateDto) {
        Title findTitle = titleRepository.findById(id).orElseThrow();
        findTitle.setName(titleUpdateDto.getName());
        findTitle.setDescription(titleUpdateDto.getDescription());
        findTitle.setButtonText(titleUpdateDto.getButtonText());
        titleRepository.save(findTitle);
        return titleUpdateDto;
    }
}
