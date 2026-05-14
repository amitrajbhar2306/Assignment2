package com.example.Assignment2.service;

import com.example.Assignment2.entity.CartItem;
import com.example.Assignment2.entity.Order;
import com.example.Assignment2.entity.OrderItem;
import com.example.Assignment2.entity.Product;
import com.example.Assignment2.repository.CartItemRepository;
import com.example.Assignment2.repository.OrderItemRepository;
import com.example.Assignment2.repository.OrderRepository;
import com.example.Assignment2.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final CartItemRepository cartItemRepository;

    private final ProductRepository productRepository;

    private final OrderRepository orderRepository;

    private final OrderItemRepository orderItemRepository;

    public OrderService(
            CartItemRepository cartItemRepository,
            ProductRepository productRepository,
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository
    ) {
        this.cartItemRepository = cartItemRepository;

        this.productRepository = productRepository;

        this.orderRepository = orderRepository;

        this.orderItemRepository = orderItemRepository;
    }


    public String checkout(Long cartId, Long userId) {

        List<CartItem> cartItems = cartItemRepository
                        .findByCartId(cartId);

        double total = 0;

        // Validate Inventory
        for (CartItem item : cartItems) {

            Product product = productRepository.findById(item.getProductId())
                            .orElseThrow();

            // Inventory Check
            if (product.getQuantity() < item.getQuantity()) {

                throw new RuntimeException(product.getName() + " Out Of Stock");
            }

            total += product.getPrice() * item.getQuantity();
        }

        // Create Order
        Order order = new Order();

        order.setUserId(userId);

        order.setTotalAmount(total);

        order.setStatus("PLACED");

        Order savedOrder = orderRepository.save(order);

        // Save Order Items
        for (CartItem item : cartItems) {
            Product product = productRepository.findById(item.getProductId())
                            .orElseThrow();

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(savedOrder.getId());

            orderItem.setProductId(product.getId());

            orderItem.setQuantity(item.getQuantity());

            orderItem.setPrice(product.getPrice());

            orderItemRepository.save(orderItem);

            // Reduce Inventory
            product.setQuantity(product.getQuantity() - item.getQuantity());

            productRepository.save(product);

            // Clear Cart
            cartItemRepository.delete(item);
        }

        return "Order Placed Successfully";
    }
}