package com.pawstore.service;

import com.pawstore.dto.OrderItemResponse;
import com.pawstore.dto.OrderResponse;
import com.pawstore.entity.*;
import com.pawstore.exception.ResourceNotFoundException;
import com.pawstore.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        CartRepository cartRepository,
                        ProductRepository productRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // ── CHECKOUT ────────────────────────────────────────────────────
    // SERIALIZABLE isolation prevents two concurrent checkouts from
    // both reading stock = 1, both passing validation, and both
    // decrementing — which would result in stock going negative.
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public OrderResponse checkout(String email) {

        // 1. find user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", 0L));

        // 2. find cart
        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // 3. validate stock for every item before touching anything
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for: " + product.getName() +
                                ". Available: " + product.getStockQuantity() +
                                ", requested: " + cartItem.getQuantity()
                );
            }
        }

        // 4. calculate total
        BigDecimal total = cart.getItems().stream()
                .map(item -> item.getProduct().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 5. create order
        Order order = new Order();
        order.setUserId(user.getId());
        order.setTotal(total);
        order.setStatus("PENDING");
        order.setCreatedAt(LocalDateTime.now());

        // 6. create order items + decrement stock
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            orderItem.setCreatedAt(LocalDateTime.now());
            order.getItems().add(orderItem);

            // decrement stock
            product.setStockQuantity(
                    product.getStockQuantity() - cartItem.getQuantity()
            );
            productRepository.save(product);
        }

        orderRepository.save(order);

        // 7. clear cart
        cart.getItems().clear();
        cartRepository.save(cart);

        return toResponse(order);
    }

    // ── GET ORDERS FOR USER ─────────────────────────────────────────
    public List<OrderResponse> getOrdersForUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", 0L));

        return orderRepository.findByUserId(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ── GET SINGLE ORDER ────────────────────────────────────────────
    public OrderResponse getOrderById(String email, Long orderId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", 0L));

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", orderId));

        // prevent users from seeing other users' orders
        if (!order.getUserId().equals(user.getId())) {
            throw new RuntimeException("Access denied");
        }

        return toResponse(order);
    }

    // ── MAP TO DTO ──────────────────────────────────────────────────
    private OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = order.getItems().stream()
                .map(item -> {
                    BigDecimal subtotal = item.getUnitPrice()
                            .multiply(BigDecimal.valueOf(item.getQuantity()));
                    return new OrderItemResponse(
                            item.getProduct().getName(),
                            item.getQuantity(),
                            item.getUnitPrice(),
                            subtotal
                    );
                }).toList();

        return new OrderResponse(
                order.getId(),
                order.getStatus(),
                items,
                order.getTotal(),
                order.getCreatedAt()
        );
    }
}