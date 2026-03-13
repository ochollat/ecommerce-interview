package com.example.ecommerce.products.service;

import com.example.ecommerce.products.dto.ProductDTO;
import com.example.ecommerce.products.dto.ProductFiltersDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    Page<ProductDTO> findAll(ProductFiltersDTO filters,Pageable pageable);

    ProductDTO findById(Long id);

    ProductDTO save(ProductDTO product);
}
