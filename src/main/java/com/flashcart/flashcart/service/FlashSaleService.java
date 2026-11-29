package com.flashcart.flashcart.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.flashcart.flashcart.repository.OrderRepository;
import com.flashcart.flashcart.repository.ProductRepository;
import com.flashcart.flashcart.model.Product;
import com.flashcart.flashcart.model.Order;

import jakarta.transaction.Transactional;

@Service
public class FlashSaleService {
    

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Transactional
    public String purchaseProduct(Long productId, String userEmail) {
        
        // 1. Find the product inside our database
        Product product = productRepository.findById(productId)
        .orElseThrow(()-> new RuntimeException("Product not found"));

        // 2. Check if there is enough stock available
        if(product.getStock() <= 0){

            logOrder(productId, userEmail, "FAILED_SOLD_OUT");
            return "SOLD_OUT";

        }

        // 3. Decrement the stock count by 1
        product.setStock(product.getStock() - 1);

        try{

            // 4. Save the updated product. 
            // If another user updated this row first, Hibernate automatically
            // throws an ObjectOptimisticLockingFailureException here!
            productRepository.save(product);

             // 5. Log the successful order
             logOrder(productId, userEmail, "SUCCESS");     
             return "SUCCESS";

        }catch(Exception e) {
            logOrder(productId, userEmail, "FAILED_CONCURRENCY_CONCLUSION");
            return "TRY_AGAIN";
        }

     }

     // Helper method to keep our transaction log organized
    private void logOrder(Long productId, String userEmail, String status) {
        Order order = new Order();
        order.setProductId(productId);
        order.setUserEmail(userEmail);
        order.setStatus(status);
        order.setOrderTime(LocalDateTime.now());
        orderRepository.save(order);
    }


}
