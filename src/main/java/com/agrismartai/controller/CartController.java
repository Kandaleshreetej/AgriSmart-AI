package com.agrismartai.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.agrismartai.dto.CartRequest;
import com.agrismartai.dto.UpdateCartRequest;
import com.agrismartai.model.Cart;
import com.agrismartai.service.CartService;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:5173")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public Cart addToCart(@RequestBody CartRequest request) {

        return cartService.addToCart(
                request.getProductId(),
                request.getQuantity()
        );
    }
    
    @GetMapping("/user/{userId}")
    public List<Cart> getUserCart(
            @PathVariable Long userId) {

        return cartService.getCartByUser(userId);

    }
    
    @GetMapping("/my-cart")
    public List<Cart> getMyCart() {

        return cartService.getMyCart();
    }
    
    @PutMapping("/update/{cartId}")
    public Cart updateQuantity(
            @PathVariable Long cartId,
            @RequestBody UpdateCartRequest request) {

        return cartService.updateQuantity(
                cartId,
                request.getQuantity()
        );
    }
    
    @DeleteMapping("/remove/{cartId}")
    public String removeCartItem(
            @PathVariable Long cartId) {

        return cartService.removeCartItem(cartId);
    }
    
    @DeleteMapping("/clear/{userId}")
    public String clearCart(
            @PathVariable Long userId) {

        return cartService.clearCart(userId);
    }
    
    @GetMapping("/total/{userId}")
    public Double getCartTotal(
            @PathVariable Long userId) {

        return cartService.getCartTotal(userId);
    }
    
    @DeleteMapping("/clear")
    public String clearMyCart() {

        return cartService.clearMyCart();
    }
    
    @GetMapping("/my-total")
    public Double getMyCartTotal() {

        return cartService.getMyCartTotal();
    }
}