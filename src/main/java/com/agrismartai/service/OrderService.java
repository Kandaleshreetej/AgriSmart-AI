package com.agrismartai.service;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.agrismartai.dto.CheckoutRequest;
import com.agrismartai.model.Cart;
import com.agrismartai.model.Order;
import com.agrismartai.model.OrderItem;
import com.agrismartai.model.OrderStatus;
import com.agrismartai.model.Product;
import com.agrismartai.model.User;
import com.agrismartai.repository.CartRepository;
import com.agrismartai.repository.OrderRepository;
import com.agrismartai.repository.UserRepository;
import com.agrismartai.exception.OrderNotFoundException;
import com.agrismartai.exception.InvalidOrderStatusException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.agrismartai.exception.UnauthorizedOrderException;


@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public OrderService(
            OrderRepository orderRepository,
            CartRepository cartRepository,
            UserRepository userRepository) {

        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }
    
    @Transactional
    public Order checkout(CheckoutRequest request) {

    	User user = getAuthenticatedUser();
    	
    	List<Cart> cartItems =
    	        cartRepository.findByUserId(user.getId());
    	
    	if (cartItems.isEmpty()) {

    	    throw new RuntimeException(
    	            "Cannot checkout. Cart is empty"
    	    );
    	}
    	
    	Order order = new Order();

    	order.setUser(user);

    	order.setOrderDate(LocalDateTime.now());

    	order.setStatus(OrderStatus.PLACED);

    	order.setShippingAddress(
    	        request.getShippingAddress()
    	);

    	order.setPaymentMethod(
    	        request.getPaymentMethod()
    	);

    	order.setTotalAmount(0.0);
    	
    	
    	double totalAmount = 0.0;

    	for (Cart cart : cartItems) {

    	    Product product = cart.getProduct();

    	    Integer quantity = cart.getQuantity();

    	    Double price = product.getPrice();

    	    Double subtotal = quantity * price;

    	    OrderItem orderItem = new OrderItem();

    	    orderItem.setProduct(product);

    	    orderItem.setQuantity(quantity);

    	    orderItem.setPrice(price);

    	    orderItem.setSubtotal(subtotal);

    	    order.addOrderItem(orderItem);

    	    totalAmount += subtotal;
    	}
    	
    	order.setTotalAmount(totalAmount);
    	
    	Order savedOrder = orderRepository.save(order);
    	
    	cartRepository.deleteByUserId(
    			user.getId()
    	);
    	
    	return savedOrder;	
    }
    public List<Order> getOrdersByUser(Long userId) {

        return orderRepository.findByUserId(userId);
    }
    public Order getOrderById(Long id) {

        // Get currently logged-in user from JWT
        User user = getAuthenticatedUser();

        // Find the order
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found with ID: " + id
                        )
                );

        // Check whether this order belongs to logged-in user
        if (!order.getUser().getId().equals(user.getId())) {
        	
        	throw new UnauthorizedOrderException(
        	        "You are not authorized to access this order"
        	);
        }

        return order;
    }
    public Order cancelOrder(Long id) {

        // Get logged-in user from JWT
        User user = getAuthenticatedUser();

        // Find order
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found with ID: " + id
                        )
                );

        // Check order ownership
        if (!order.getUser().getId().equals(user.getId())) {

            throw new UnauthorizedOrderException(
                    "You are not authorized to cancel this order"
            );
        }

        // Order can only be cancelled when it is PLACED
        if (order.getStatus() != OrderStatus.PLACED) {

            throw new InvalidOrderStatusException(
                    "Order cannot be cancelled because its current status is: "
                    + order.getStatus()
            );
        }

        // Change status
        order.setStatus(OrderStatus.CANCELLED);

        // Save updated order
        return orderRepository.save(order);
    }
    public Order updateOrderStatus(
            Long id,
            OrderStatus newStatus) {

    	Order order = orderRepository.findById(id)
    	        .orElseThrow(() ->
    	                new OrderNotFoundException(
    	                        "Order not found with ID: " + id
    	                )
    	        );
        OrderStatus currentStatus = order.getStatus();

        boolean validTransition = false;

        switch (currentStatus) {

            case PLACED:

                if (newStatus == OrderStatus.CONFIRMED ||
                    newStatus == OrderStatus.CANCELLED) {

                    validTransition = true;
                }

                break;

            case CONFIRMED:

                if (newStatus == OrderStatus.SHIPPED) {

                    validTransition = true;
                }

                break;

            case SHIPPED:

                if (newStatus == OrderStatus.OUT_FOR_DELIVERY) {

                    validTransition = true;
                }

                break;

            case OUT_FOR_DELIVERY:

                if (newStatus == OrderStatus.DELIVERED) {

                    validTransition = true;
                }

                break;

            case DELIVERED:
            case CANCELLED:

                validTransition = false;

                break;
        }

        if (!validTransition) {

        	throw new InvalidOrderStatusException(
        	        "Invalid order status transition: "
        	        + currentStatus
        	        + " → "
        	        + newStatus
        	);
        }

        order.setStatus(newStatus);

        return orderRepository.save(order);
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
    
    public List<Order> getMyOrders() {

        User user = getAuthenticatedUser();

        return orderRepository.findByUserId(user.getId());
    }
}