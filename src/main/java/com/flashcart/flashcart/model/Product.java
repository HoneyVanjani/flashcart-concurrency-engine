package com.flashcart.flashcart.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity 
@Table(name = "products")
@Getter 
@Setter 
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String name;

    private Integer stock;

    private Double price;

    // This is the Optimistic Locking version field// This is the Optimistic Locking version field
    @Version 
    private Integer version;
}
