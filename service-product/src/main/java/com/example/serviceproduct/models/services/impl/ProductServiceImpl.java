package com.example.serviceproduct.models.services.impl;

import com.example.serviceproduct.models.dto.req.ProductReq;
import com.example.serviceproduct.models.dto.res.APIResponse;
import com.example.serviceproduct.models.dto.res.Category;
import com.example.serviceproduct.models.entities.Product;
import com.example.serviceproduct.models.repositories.IProductRepository;
import com.example.serviceproduct.models.services.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
    private final IProductRepository productRepository;
    private final RestTemplate restTemplate;

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product addNew(ProductReq req) {
        if(!existByCategory(req.getCategoryId())) {
            throw new RuntimeException("Category not found");
        }
        return productRepository.save(
                Product.builder()
                        .name(req.getName())
                        .description(req.getDescription())
                        .price(req.getPrice())
                        .quantity(req.getQuantity())
                        .categoryId(req.getCategoryId())
                        .build()
        );
    }

    public boolean existByCategory(Long id) {
        String url = "http://service-category/api/v1/categories/" + id;
        Category category = restTemplate.getForObject(url, Category.class);
        return category != null;
    }
}
