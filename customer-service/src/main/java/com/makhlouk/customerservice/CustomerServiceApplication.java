package com.makhlouk.customerservice;

import com.makhlouk.customerservice.config.CustomerConfigParams;
import com.makhlouk.customerservice.entities.Customer;
import com.makhlouk.customerservice.repository.CustomerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.List;

@Slf4j
@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedCustomers(CustomerRepository customerRepository) {
        return args -> {
            List<Customer> initialCustomers = List.of(
                    Customer.builder().name("Anass").email("anass@example.com").build(),
                    Customer.builder().name("Salma").email("salma@example.com").build(),
                    Customer.builder().name("Karim").email("karim@example.com").build()
            );
            customerRepository.saveAll(initialCustomers)
                    .forEach(customer -> log.info("Seeded customer [id={}, name={}, email={}]",
                            customer.getId(), customer.getName(), customer.getEmail()));
        };
    }
}
