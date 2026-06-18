package com.example.servicecategory.models.services.impl;

import com.example.servicecategory.models.dto.req.CategoryReq;
import com.example.servicecategory.models.entities.Category;
import com.example.servicecategory.models.repositories.ICategoryRepository;
import com.example.servicecategory.models.services.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements ICategoryService {
    private final ICategoryRepository categoryRepository;

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category addNew(CategoryReq req) {
        return categoryRepository.save(
                Category.builder()
                        .name(req.getName())
                        .build()
        );
    }
}
