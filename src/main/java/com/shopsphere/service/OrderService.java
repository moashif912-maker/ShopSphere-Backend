package com.shopsphere.service;

import com.shopsphere.entity.Order;
import com.shopsphere.entity.Product;
import com.shopsphere.entity.User;
import com.shopsphere.repository.OrderRepository;
import com.shopsphere.repository.ProductRepository;
import com.shopsphere.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    // Create Order
    public Order createOrder(Long userId, Long productId, Integer quantity) {
        Optional<User> user = userRepository.findById(userId);
        Optional<Product> product = productRepository.findById(productId);

        if (user.isPresent() && product.isPresent()) {
            Product prod = product.get();

            // Check stock
            if (prod.getStock() < quantity) {
                throw new RuntimeException("Insufficient stock");
            }

            Order order = new Order();
            order.setUser(user.get());
            order.setProduct(prod);
            order.setQuantity(quantity);
            order.setTotalPrice(prod.getPrice() * quantity);
            order.setStatus("PENDING");
            order.setCreatedAt(java.time.LocalDateTime.now().toString());

            // Reduce stock
            prod.setStock(prod.getStock() - quantity);
            productRepository.save(prod);

            return orderRepository.save(order);
        }
        throw new RuntimeException("User or Product not found");
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get Order by ID
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    // Get Orders by User
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUser_Id(userId);
    }

    // Update Order Status
    public Order updateOrderStatus(Long id, String status) {
        Optional<Order> order = orderRepository.findById(id);
        if (order.isPresent()) {
            Order ord = order.get();
            ord.setStatus(status);
            return orderRepository.save(ord);
        }
        return null;
    }
}