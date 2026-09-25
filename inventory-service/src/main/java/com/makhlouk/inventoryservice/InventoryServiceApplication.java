package com.makhlouk.inventoryservice;

import com.makhlouk.inventoryservice.entities.Product;
import com.makhlouk.inventoryservice.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.UUID;

@Slf4j
@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            List<Product> initialProducts = List.of(
                    Product.builder()
                            .id(UUID.randomUUID().toString())
                            .name("Laptop")
                            .price(4500)
                            .quantity(14)
                            .build(),
                    Product.builder()
                            .id(UUID.randomUUID().toString())
                            .name("Printer")
                            .price(1350)
                            .quantity(9)
                            .build(),
                    Product.builder()
                            .id(UUID.randomUUID().toString())
                            .name("Smartphone")
                            .price(5200)
                            .quantity(7)
                            .build()
            );
            productRepository.saveAll(initialProducts)
                    .forEach(product -> log.info("Seeded product: {}", product));
        };
    }
}
