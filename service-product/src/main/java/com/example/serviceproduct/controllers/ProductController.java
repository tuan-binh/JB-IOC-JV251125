package com.example.serviceproduct.controllers;

import com.example.serviceproduct.models.dto.req.ProductReq;
import com.example.serviceproduct.models.dto.res.APIResponse;
import com.example.serviceproduct.models.services.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final IProductService productService;

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(
                APIResponse.builder()
                        .code(200)
                        .message("Success")
                        .data(productService.findAll())
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody ProductReq req) {
        return ResponseEntity.status(201).body(
                APIResponse.builder()
                        .code(201)
                        .message("Created")
                        .data(productService.addNew(req))
                        .build()
        );
    }

}
