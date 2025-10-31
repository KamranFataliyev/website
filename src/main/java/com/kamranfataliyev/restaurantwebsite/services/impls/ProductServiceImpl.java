package com.kamranfataliyev.restaurantwebsite.services.impls;

import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductAdminDto;
import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductCreateDto;
import com.kamranfataliyev.restaurantwebsite.dtos.product.ProductUpdateDto;
import com.kamranfataliyev.restaurantwebsite.models.Product;
import com.kamranfataliyev.restaurantwebsite.repositories.ProductRepository;
import com.kamranfataliyev.restaurantwebsite.services.ProductService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public ProductServiceImpl(ProductRepository productRepository, ModelMapper modelMapper) {
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<ProductAdminDto> getAdminProducts() {
        List<Product> findProducts = productRepository.findAll();
        List<ProductAdminDto> products = findProducts.stream().map(product -> modelMapper.map(product,ProductAdminDto.class)).collect(Collectors.toList());
        return products;
    }

    @Override
    public void createProduct(ProductCreateDto productCreateDto) {
        Product product = modelMapper.map(productCreateDto,Product.class);
        productRepository.save(product);
    }

    @Override
    public ProductUpdateDto getUpdateProduct(Long id) {
        Product findProduct = productRepository.findById(id).orElseThrow();
        ProductUpdateDto productUpdateDto =new ProductUpdateDto(findProduct.getName(),findProduct.getDescription(),findProduct.getImageUrl(),findProduct.getPrice(),findProduct.getCategory());
        return productUpdateDto;
    }

    @Override
    public ProductUpdateDto updateProduct(Long id, ProductUpdateDto productUpdateDto) {
        Product findProduct = productRepository.findById(id).orElseThrow();
        findProduct.setName(productUpdateDto.getName());
        findProduct.setPrice(productUpdateDto.getPrice());
        findProduct.setDescription(productUpdateDto.getDescription());
        findProduct.setImageUrl(productUpdateDto.getImageUrl());
        findProduct.setCategory(productUpdateDto.getCategory());
        productRepository.save(findProduct);
        return productUpdateDto;
    }

    @Override
    public void removeProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow();
        productRepository.delete(product);
    }


}
