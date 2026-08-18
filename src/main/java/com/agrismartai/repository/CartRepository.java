package com.agrismartai.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agrismartai.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

    // Get all cart items of a user
    List<Cart> findByUserId(Long userId);

    // Find a specific product in a user's cart
    Optional<Cart> findByUserIdAndProductId(Long userId, Long productId);

    // Delete all cart items of a user
    void deleteByUserId(Long userId);
}