package com.example.ecommerce.products.factory;

import com.example.ecommerce.products.dto.ProductDTO;
import com.example.ecommerce.products.entity.Product;

public class ProductFactory {
    public static ProductDTO toDTO(Product product) {
        boolean inStock = product.getStock() > 0;
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                inStock,
                product.getCategory(),
                product.getCreatedAt());
    }

    public static Product toEntity(ProductDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.name());
        product.setCategory(productDTO.category());
        product.setPrice(productDTO.price());
        product.setStock(productDTO.stock());
        product.setDescription(productDTO.description());
        return product;
    }
}
