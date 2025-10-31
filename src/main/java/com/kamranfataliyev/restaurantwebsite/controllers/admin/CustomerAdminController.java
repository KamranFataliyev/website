package com.kamranfataliyev.restaurantwebsite.controllers.admin;

import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerUpdateDto;
import com.kamranfataliyev.restaurantwebsite.services.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CustomerAdminController {

    private final CustomerService customerService;

    public CustomerAdminController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/admin/customer")
    public String index(Model model){
        List<CustomerAdminDto> customerAdminDtos = customerService.getAdminCustomer();
        model.addAttribute("customers",customerAdminDtos);
        return "/admin/customer/index";
    }

    @GetMapping("/admin/customer/create")
    public String create(){
        return "/admin/customer/create";
    }

    @PostMapping("/admin/customer/create")
    public String create(CustomerCreateDto customerCreateDto){
        customerService.createCustomer(customerCreateDto);
        return "redirect:/admin/customer";
    }


    @GetMapping("/admin/customer/edit/{id}")
    public String update(@PathVariable Long id , Model model){
        CustomerUpdateDto customerUpdateDto = customerService.getUpdateCustomer(id);
        model.addAttribute("customer", customerUpdateDto);
        return "/admin/customer/update";
    }

    @PostMapping("/admin/customer/edit/{id}")
    public String update(@PathVariable Long id , CustomerUpdateDto customerUpdateDto){
        customerService.updateCustomer(id,customerUpdateDto);
        return "redirect:/admin/customer";
    }

    @GetMapping("/admin/customer/remove/{id}")
    public String deleteCustomer(@PathVariable Long id){
        return "/admin/customer/remove";
    }

    @PostMapping("/admin/customer/remove/{id}")
    public String removeCustomer(@PathVariable Long id){
        customerService.removeCustomer(id);
        return "redirect:/admin/customer";
    }





}
