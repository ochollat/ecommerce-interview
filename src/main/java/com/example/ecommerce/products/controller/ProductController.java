package com.example.ecommerce.products.controller;

import com.example.ecommerce.common.dto.ApiResponse;
import com.example.ecommerce.products.dto.ProductDTO;
import com.example.ecommerce.products.dto.ProductFiltersDTO;
import com.example.ecommerce.products.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public ApiResponse<Page<ProductDTO>> findAll(
            @RequestParam ProductFiltersDTO filters,
            Pageable pageable) {
        return ApiResponse.success(
                productService.findAll(filters, pageable),
                "Products retrieved successfully"
        );
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public ApiResponse<ProductDTO> findById(@PathVariable Long id) {
        return ApiResponse.success(
                productService.findById(id),
                "Product retrieved successfully"
        );
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ApiResponse<ProductDTO> save(@RequestBody ProductDTO productDTO) {
        return ApiResponse.success(
                productService.save(productDTO),
                "Product created successfully"
        );
    }
}
