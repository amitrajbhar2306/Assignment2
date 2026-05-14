package com.example.Assignment2.controller;

import com.example.Assignment2.entity.Cart;
import com.example.Assignment2.entity.CartItem;
import com.example.Assignment2.service.CartService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping
    public Cart createCart(@RequestBody Cart cart) {

        return service.createCart(cart);
    }

//    @PostMapping("/items")
//    public CartItem addItem(@RequestBody CartItem item) {
//
//        return service.addItem(item);
//    }

    @PreAuthorize("hasAuthority('USER')")
    @PostMapping("/items")
    public CartItem addItem(@RequestBody CartItem item) {

        return service.addItem(item);
    }

    @GetMapping("/{cartId}")
    public List<CartItem> getItems(@PathVariable Long cartId) {

        return service.getItems(cartId);
    }

    @DeleteMapping("/items/{id}")
    public String removeItem(@PathVariable Long id) {

        service.removeItem(id);

        return "Item Removed";
    }
}
