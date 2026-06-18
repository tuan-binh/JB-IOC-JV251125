package com.example.servicecategory.models.services;

import com.example.servicecategory.models.dto.req.CategoryReq;
import com.example.servicecategory.models.entities.Category;

import java.util.List;
import java.util.Optional;

public interface ICategoryService {

    List<Category> findAll();

    Category addNew(CategoryReq req);

    Optional<Category> findById(Long id);

}
