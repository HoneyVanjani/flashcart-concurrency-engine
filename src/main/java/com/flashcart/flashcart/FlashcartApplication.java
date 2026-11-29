package com.flashcart.flashcart;

import com.flashcart.flashcart.model.Product;
import com.flashcart.flashcart.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FlashcartApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlashcartApplication.class, args);
    }

    // Automatically seeds a product on startup if the database is empty
    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                Product item = new Product();
                item.setName("Premium Wireless Headphones");
                item.setPrice(1.00);
                item.setStock(10);
                productRepository.save(item);
                System.out.println("✅ Sample flash sale product seeded!");
            }
        };
    }
}
