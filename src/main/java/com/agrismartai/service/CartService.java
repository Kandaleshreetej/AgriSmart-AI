package com.agrismartai.service;

import org.springframework.stereotype.Service;

import com.agrismartai.model.Cart;
import com.agrismartai.repository.CartRepository;
import com.agrismartai.repository.ProductRepository;
import com.agrismartai.repository.UserRepository;

import java.util.List;
import java.util.Optional;


import com.agrismartai.model.Product;
import com.agrismartai.model.User;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;



@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(CartRepository cartRepository,
                       ProductRepository productRepository,
                       UserRepository userRepository) {

        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }
    
    public Cart addToCart(
            Long productId,
            Integer quantity) {

        User user = getAuthenticatedUser();

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found")
                );

        Optional<Cart> existingCart =
                cartRepository.findByUserIdAndProductId(
                        user.getId(),
                        productId
                );

        if (existingCart.isPresent()) {

            Cart cart = existingCart.get();

            cart.setQuantity(
                    cart.getQuantity() + quantity
            );

            return cartRepository.save(cart);
        }

        Cart cart = new Cart();

        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(quantity);

        return cartRepository.save(cart);
    }
    
    public List<Cart> getMyCart() {

        User user = getAuthenticatedUser();

        return cartRepository.findByUserId(user.getId());
    }
    
    public List<Cart> getCartByUser(Long userId) {

        return cartRepository.findByUserId(userId);

    }
    public Cart updateQuantity(Long cartId, Integer quantity) {

        User user = getAuthenticatedUser();

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found")
                );

        if (!cart.getUser().getId().equals(user.getId())) {
            throw new RuntimeException(
                    "You are not authorized to update this cart item"
            );
        }

        if (quantity <= 0) {
            throw new RuntimeException(
                    "Quantity must be greater than 0"
            );
        }

        cart.setQuantity(quantity);

        return cartRepository.save(cart);
    }
    
    public String removeCartItem(Long cartId) {

        User user = getAuthenticatedUser();

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found")
                );

        if (!cart.getUser().getId().equals(user.getId())) {
            throw new RuntimeException(
                    "You are not authorized to remove this cart item"
            );
        }

        cartRepository.delete(cart);

        return "Cart item removed successfully";
    }
    
    public String clearCart(Long userId) {

        cartRepository.deleteByUserId(userId);

        return "Cart Cleared Successfully";
    }
    
    public Double getCartTotal(Long userId) {

        List<Cart> cartItems =
                cartRepository.findByUserId(userId);

        return cartItems.stream()
                .mapToDouble(Cart::getTotalPrice)
                .sum();
    }
    private User getAuthenticatedUser() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated()) {

            throw new RuntimeException(
                    "User is not authenticated"
            );
        }

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Authenticated user not found"
                        )
                );
    }
    
    public String clearMyCart() {

        User user = getAuthenticatedUser();

        List<Cart> cartItems =
                cartRepository.findByUserId(user.getId());

        cartRepository.deleteAll(cartItems);

        return "Cart cleared successfully";
    }
    
    public Double getMyCartTotal() {

        User user = getAuthenticatedUser();

        return getCartTotal(user.getId());
    }
     
}