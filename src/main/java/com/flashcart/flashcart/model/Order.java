package com.flashcart.flashcart.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity 
@Table (name = "orders")
@Getter 
@Setter 
public class Order {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;

    private String userEmail;

    private String status;// Values will be: QUEUED, SUCCESS, or FAILED_SOLD_OUT

    private LocalDateTime orderTime;
    


}
