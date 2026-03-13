package com.example.ecommerce.products.repository;

import com.example.ecommerce.products.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
