package com.example.Assignment2.service;

import com.example.Assignment2.entity.Cart;
import com.example.Assignment2.entity.CartItem;
import com.example.Assignment2.repository.CartItemRepository;
import com.example.Assignment2.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;

    private final CartItemRepository itemRepository;

    public CartService(CartRepository cartRepository, CartItemRepository itemRepository) {
        this.cartRepository = cartRepository;
        this.itemRepository = itemRepository;
    }

    public Cart createCart(Cart cart) {

        return cartRepository.save(cart);
    }


    public CartItem addItem(CartItem item) {

        return itemRepository.save(item);
    }

    public List<CartItem> getItems(Long cartId) {

        return itemRepository.findByCartId(cartId);
    }


    public void removeItem(Long id) {

        itemRepository.deleteById(id);
    }
}
