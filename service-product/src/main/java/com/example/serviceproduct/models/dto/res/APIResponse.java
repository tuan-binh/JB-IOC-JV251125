package com.example.serviceproduct.models.dto.res;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class APIResponse<T> {
    private String message;
    private int code;
    private T data;
}
