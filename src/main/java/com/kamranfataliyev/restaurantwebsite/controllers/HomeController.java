package com.kamranfataliyev.restaurantwebsite.controllers;

import com.kamranfataliyev.restaurantwebsite.models.*;
import com.kamranfataliyev.restaurantwebsite.services.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {
    private final AboutService aboutService;
    private final BookingService bookingService;
    private final CategoryService categoryService;
    private final CampaignService campaignService;
    private final CustomerService customerService;
    private final ProductService productService;
    private final TitleService titleService;

    public HomeController(AboutService aboutService, BookingService bookingService, CategoryService categoryService, CampaignService campaignService, CustomerService customerService, ProductService productService, TitleService titleService) {
        this.aboutService = aboutService;
        this.bookingService = bookingService;
        this.categoryService = categoryService;
        this.campaignService = campaignService;
        this.customerService = customerService;
        this.productService = productService;
        this.titleService = titleService;
    }

    @GetMapping("/")
    public String home(Model model){

        List<About> abouts = aboutService.getAllAbouts();
        List<Product> products = productService.getAllProducts();
        List<Title> titles = titleService.getAllTitles();
        List<Customer> customers = customerService.getAllCustomers();
        List<Campaign> campaigns = campaignService.getAllCampaigns();
        Title title = titles.isEmpty() ? new Title() : titles.get(0);

        model.addAttribute("campaigns",campaigns);
        model.addAttribute("titles", title);
        model.addAttribute("abouts", abouts);
        model.addAttribute("products", products);
        model.addAttribute("customers", customers);

        return "index";
    }



}
