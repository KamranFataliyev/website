package com.kamranfataliyev.restaurantwebsite.controllers.admin;

import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductUpdateDto;
import com.kamranfataliyev.restaurantwebsite.services.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MenuAdminController {

    private final ProductService productService;

    public MenuAdminController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/admin/menu")
    public String index(Model model){
        List<ProductAdminDto> productAdminDtos = productService.getAdminProducts();
        model.addAttribute("products", productAdminDtos);
        return "/admin/menu/index";
    }

    @GetMapping("/admin/menu/create")
    public String create(){
        return "/admin/menu/create";
    }

    @PostMapping("/admin/menu/create")
    public String create(ProductCreateDto productCreateDto){
        productService.createProduct(productCreateDto);
        return "redirect:/admin/menu";
    }

    @GetMapping("/admin/menu/edit/{id}")
    public String update(@PathVariable Long id,Model model){
        ProductUpdateDto productUpdateDto = productService.getUpdateProduct(id);
        model.addAttribute("product", productUpdateDto);
        return "/admin/menu/update";
    }

    @PostMapping("/admin/menu/edit/{id}")
    public String update(@PathVariable Long id,ProductUpdateDto productUpdateDto){
        ProductUpdateDto updateProduct = productService.updateProduct(id,productUpdateDto);
        return "redirect:/admin/menu";
    }

    @GetMapping("/admin/menu/remove/{id}")
    public String deleteProduct(@PathVariable Long id){
        return "/admin/menu/remove";
    }

    @PostMapping("/admin/menu/remove/{id}")
    public String removeProduct(@PathVariable Long id){
        productService.removeProduct(id);
        return "redirect:/admin/menu";
    }







}
