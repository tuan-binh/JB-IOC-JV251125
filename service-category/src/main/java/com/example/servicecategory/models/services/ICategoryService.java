package com.example.servicecategory.models.services;

import com.example.servicecategory.models.dto.req.CategoryReq;
import com.example.servicecategory.models.entities.Category;

import java.util.List;

public interface ICategoryService {

    List<Category> findAll();

    Category addNew(CategoryReq req);

}
