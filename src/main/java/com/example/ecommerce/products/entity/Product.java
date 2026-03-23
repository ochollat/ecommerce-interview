package com.example.ecommerce.products.entity;

import com.example.ecommerce.common.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class Product extends BaseEntity {
    private String name;

    private String description;

    private BigDecimal price;

    private long stock;

    private String category;

}
