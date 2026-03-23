package com.example.ecommerce.cart.entity;

import com.example.ecommerce.common.entity.BaseEntity;
import com.example.ecommerce.products.entity.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "cart_items")
public class CartItem extends BaseEntity {

    @Column(nullable = false)
    private int quantity;

    @Column(name = "added_at")
    private LocalDateTime addedAt;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @PrePersist
    private void prePersist() {
        this.addedAt = LocalDateTime.now();
    }
}
