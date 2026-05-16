package com.pawstore.controller;

import com.pawstore.dto.CartItemRequest;
import com.pawstore.dto.CartResponse;
import com.pawstore.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public ResponseEntity<CartResponse> getCart(Principal principal) {
        return ResponseEntity.ok(cartService.getCart(principal.getName()));
    }

    @PostMapping("/items")
    public ResponseEntity<CartResponse> addItem(Principal principal,
                                                @RequestBody CartItemRequest request) {
        return ResponseEntity.ok(cartService.addItem(principal.getName(), request));
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<CartResponse> removeItem(Principal principal,
                                                   @PathVariable Long cartItemId) {
        return ResponseEntity.ok(cartService.removeItem(principal.getName(), cartItemId));
    }
}