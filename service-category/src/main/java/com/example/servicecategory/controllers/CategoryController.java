package com.example.servicecategory.controllers;

import com.example.servicecategory.models.dto.req.CategoryReq;
import com.example.servicecategory.models.dto.res.APIResponse;
import com.example.servicecategory.models.services.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final ICategoryService categoryService;

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(
                APIResponse.builder()
                        .code(200)
                        .message("Success")
                        .data(categoryService.findAll())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        var category = categoryService.findById(id);
        return category.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(404).body(null));
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody CategoryReq req) {
        return ResponseEntity.status(201).body(
                APIResponse.builder()
                        .code(201)
                        .message("Created")
                        .data(categoryService.addNew(req))
                        .build()
        );
    }

}
