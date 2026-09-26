package com.makhlouk.billingservice;

import com.makhlouk.billingservice.entities.Bill;
import com.makhlouk.billingservice.entities.ProductItem;
import com.makhlouk.billingservice.feign.CustomerRestClient;
import com.makhlouk.billingservice.feign.ProductRestClient;
import com.makhlouk.billingservice.model.Customer;
import com.makhlouk.billingservice.model.Product;
import com.makhlouk.billingservice.repository.BillRepository;
import com.makhlouk.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedBills(BillRepository billRepository,
                                ProductItemRepository productItemRepository,
                                CustomerRestClient customerRestClient,
                                ProductRestClient productRestClient) {
        return args -> {
            Collection<Customer> customers = customerRestClient.getAllCustomers().getContent();
            Collection<Product> products = productRestClient.getAllProducts().getContent();

            for (Customer customer : customers) {
                Bill savedBill = billRepository.save(Bill.builder()
                        .billingDate(new Date())
                        .customerId(customer.getId())
                        .build());

                List<ProductItem> items = products.stream()
                        .map(product -> ProductItem.builder()
                                .bill(savedBill)
                                .productId(product.getId())
                                .quantity(ThreadLocalRandom.current().nextInt(1, 11))
                                .unitPrice(product.getPrice())
                                .build())
                        .toList();
                productItemRepository.saveAll(items);
            }
        };
    }
}
