package com.example.ecommerce.cart.entity;

import com.example.ecommerce.common.entity.BaseEntity;
import com.example.ecommerce.products.entity.Product;
import com.example.ecommerce.tenancy.entity.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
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
    private Long quantity;

    private LocalDateTime addedAt;

    @ManyToOne
    private User user;

    @ManyToOne
    private Product product;
}
