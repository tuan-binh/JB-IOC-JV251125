package com.example.serviceproduct.models.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductReq {
    @NotBlank(message = "name must not be empty")
    private String name;

    private String description;

    @NotNull(message = "price must not be null")
    @Positive(message = "price must be positive")
    private Double price;

    @NotNull(message = "quantity must not be null")
    @Positive(message = "quantity must be positive")
    private Integer quantity;

    private Long categoryId;
}
