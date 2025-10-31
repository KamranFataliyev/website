package com.kamranfataliyev.restaurantwebsite.services.impls;
import com.kamranfataliyev.restaurantwebsite.models.Category;
import com.kamranfataliyev.restaurantwebsite.repositories.CategoryRepository;
import com.kamranfataliyev.restaurantwebsite.repositories.CustomerRepository;
import com.kamranfataliyev.restaurantwebsite.services.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}
