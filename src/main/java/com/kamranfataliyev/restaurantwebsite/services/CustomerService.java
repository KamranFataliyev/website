package com.kamranfataliyev.restaurantwebsite.services;

import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.About;
import com.kamranfataliyev.restaurantwebsite.models.Customer;

import java.util.List;

public interface CustomerService {
    List<CustomerAdminDto> getAdminCustomer();

    List<Customer> getAllCustomers();

    void createCustomer(CustomerCreateDto customerCreateDto);

    CustomerUpdateDto getUpdateCustomer(Long id);

    CustomerUpdateDto updateCustomer(Long id, CustomerUpdateDto customerUpdateDto);

    void removeCustomer(Long id);
}
