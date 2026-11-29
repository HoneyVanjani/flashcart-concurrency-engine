package com.flashcart.flashcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flashcart.flashcart.model.Order;

@Repository 
public interface OrderRepository extends JpaRepository<Order, Long> {
    // This will handle inserting the transaction logs when users click 'Buy'
}
