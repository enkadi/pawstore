package com.pawstore.controller;

import com.pawstore.dto.OrderResponse;
import com.pawstore.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<OrderResponse> checkout(Principal principal) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderService.checkout(principal.getName()));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getMyOrders(Principal principal) {
        return ResponseEntity.ok(
                orderService.getOrdersForUser(principal.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(Principal principal,
                                                      @PathVariable Long id) {
        return ResponseEntity.ok(
                orderService.getOrderById(principal.getName(), id));
    }
}