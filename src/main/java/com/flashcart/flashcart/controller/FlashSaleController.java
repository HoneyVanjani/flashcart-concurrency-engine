package com.flashcart.flashcart.controller;

import com.flashcart.flashcart.model.Order;
import com.flashcart.flashcart.model.Product;
import com.flashcart.flashcart.repository.OrderRepository;
import com.flashcart.flashcart.repository.ProductRepository;
import com.flashcart.flashcart.service.FlashSaleService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flash")
@CrossOrigin(origins = "*") // Allows our future Frontend to talk to this Backend without security blocks
public class FlashSaleController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private FlashSaleService flashSaleService;

    @Autowired
    private OrderRepository orderRepository;

    // 1. Endpoint to get the current product status
    // URL to test in browser: http://localhost:8080/api/flash/product/1
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return ResponseEntity.ok(product);
    }

    // 2. Endpoint to place a high-concurrency order
    // Triggered when someone clicks the "Buy Now" button
    @PostMapping("/purchase")
    public ResponseEntity<String> purchase(@RequestParam Long productId, @RequestParam String email) {
        String result = flashSaleService.purchaseProduct(productId, email);
        
        if (result.equals("SUCCESS")) {
            return ResponseEntity.ok("Order placed successfully!");
        } else if (result.equals("SOLD_OUT")) {
            return ResponseEntity.status(200).body("Sorry, this item is sold out!");
        } else {
            // This captures the "TRY_AGAIN" concurrency collision from our lock
            return ResponseEntity.status(409).body("Server busy. Please click buy again!");
        }

    }       

    // 3. Endpoint to fetch all order attempts for Page 2
        @GetMapping("/orders")
        public ResponseEntity<List<Order>> getAllOrders() {
            return ResponseEntity.ok(orderRepository.findAll());
        }

}

