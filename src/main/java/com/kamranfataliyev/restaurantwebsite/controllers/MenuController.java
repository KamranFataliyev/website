package com.kamranfataliyev.restaurantwebsite.controllers;

import com.kamranfataliyev.restaurantwebsite.models.Category;
import com.kamranfataliyev.restaurantwebsite.models.Product;
import com.kamranfataliyev.restaurantwebsite.services.CategoryService;
import com.kamranfataliyev.restaurantwebsite.services.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class MenuController {

    private final ProductService productService;
    private final CategoryService categoryService;

    public MenuController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping("/menu")
    public String menu(Model model) {
        List<Product> products = productService.getAllProducts();
        List<Category> categories = categoryService.getAllCategories();
        model.addAttribute("categories", categories);
        model.addAttribute("products", products);
        return "menu";
    }

}
