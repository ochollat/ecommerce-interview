package com.example.ecommerce.products.service.impl;

import com.example.ecommerce.common.exceptions.RecordNotFoundException;
import com.example.ecommerce.products.dto.ProductDTO;
import com.example.ecommerce.products.dto.ProductFiltersDTO;
import com.example.ecommerce.products.entity.Product;
import com.example.ecommerce.products.factory.ProductFactory;
import com.example.ecommerce.products.repository.ProductRepository;
import com.example.ecommerce.products.repository.ProductSpecification;
import com.example.ecommerce.products.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Page<ProductDTO> findAll(ProductFiltersDTO filters, Pageable pageable) {
        Specification<Product> spec = ProductSpecification.byFilters(filters);

        return productRepository.findAll(spec, pageable)
                .map(ProductFactory::toDTO);
    }

    @Override
    public ProductDTO findById(Long id) {
        return productRepository.findById(id)
                .map(ProductFactory::toDTO)
                .orElseThrow(() -> new RecordNotFoundException("Product not found"));
    }

    @Override
    public ProductDTO save(ProductDTO product) {
        Product productEntity = ProductFactory.toEntity(product);
        productEntity = productRepository.save(productEntity);
        return ProductFactory.toDTO(productEntity);
    }
}
