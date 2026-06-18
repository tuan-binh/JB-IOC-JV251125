package com.example.serviceproduct.models.services;

import com.example.serviceproduct.models.dto.req.ProductReq;
import com.example.serviceproduct.models.entities.Product;

import java.util.List;

public interface IProductService {

    List<Product> findAll();

    Product addNew(ProductReq req);

}
