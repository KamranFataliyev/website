package com.kamranfataliyev.restaurantwebsite.services;

import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.Product;

import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    List<ProductAdminDto> getAdminProducts();

    void createProduct(ProductCreateDto productCreateDto);


    ProductUpdateDto getUpdateProduct(Long id);

    ProductUpdateDto updateProduct(Long id, ProductUpdateDto productUpdateDto);

    void removeProduct(Long id);
}
