package com.kamranfataliyev.restaurantwebsite.services.impls;
import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.customer.CustomerUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.Customer;
import com.kamranfataliyev.restaurantwebsite.repositories.CustomerRepository;
import com.kamranfataliyev.restaurantwebsite.services.CustomerService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    public CustomerServiceImpl(CustomerRepository customerRepository, ModelMapper modelMapper) {
        this.customerRepository = customerRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public List<CustomerAdminDto> getAdminCustomer() {
        List<Customer> findCustomers = customerRepository.findAll();
        List<CustomerAdminDto> customers = findCustomers.stream().map(customer -> modelMapper.map(customer,CustomerAdminDto.class)).collect(Collectors.toList());
        return customers;
    }

    @Override
    public void createCustomer(CustomerCreateDto customerCreateDto) {
        Customer customer = modelMapper.map(customerCreateDto,Customer.class);
        customerRepository.save(customer);
    }

    @Override
    public CustomerUpdateDto getUpdateCustomer(Long id) {
        Customer findCustomer = customerRepository.findById(id).orElseThrow();
        CustomerUpdateDto customerUpdateDto = new CustomerUpdateDto(findCustomer.getImageUrl(), findCustomer.getDescription(),findCustomer.getProfession(), findCustomer.getName());
        return customerUpdateDto;
    }

    @Override
    public CustomerUpdateDto updateCustomer(Long id, CustomerUpdateDto customerUpdateDto) {
        Customer findCustomer = customerRepository.findById(id).orElseThrow();
        findCustomer.setDescription(customerUpdateDto.getDescription());
        findCustomer.setName(customerUpdateDto.getName());
        findCustomer.setImageUrl(customerUpdateDto.getImageUrl());
        findCustomer.setProfession(customerUpdateDto.getProfession());
        customerRepository.save(findCustomer);
        return customerUpdateDto;
    }

    @Override
    public void removeCustomer(Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow();
        customerRepository.delete(customer);
    }


}
