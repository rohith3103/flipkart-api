package com.ecommerce.flipkartapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    // --- PRODUCT ENDPOINTS ---

    /**
     * API to add a new product to the database.
     * URL: POST http://localhost:8080/api/products
     * Body: JSON
     */
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        // The @RequestBody annotation automatically converts 
        // the incoming JSON into a Product object.
        return productRepository.save(product);
    }

    /**
     * API to get a list of all products.
     * URL: GET http://localhost:8080/api/products
     */
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // --- ORDER ENDPOINTS ---

    /**
     * API to create a new order.
     * URL: POST http://localhost:8080/api/orders
     * Body: JSON
     */
    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order order) {
        // In a real app, you would add logic here to:
        // 1. Check if products are in stock.
        // 2. Calculate the totalPrice.
        // 3. Decrease product stock.
        // But for this demo, we just save the order.

        // This demonstrates solving a problem: saving an order.
        return orderRepository.save(order);
    }

    /**
     * API to get all orders.
     * URL: GET http://localhost:8080/api/orders
     */
    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}