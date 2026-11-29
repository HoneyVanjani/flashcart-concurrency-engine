package com.flashcart.flashcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flashcart.flashcart.model.Product;

@Repository 
public interface ProductRepository extends JpaRepository<Product,Long>{
    // JpaRepository gives us built-in methods like save() and findById() automatically!
}
