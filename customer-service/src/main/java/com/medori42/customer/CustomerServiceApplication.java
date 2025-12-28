package com.medori42.customer;

import com.medori42.customer.entities.Customer;
import com.medori42.customer.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Main application class for the Customer Service.
 *
 * @author Medori42
 */
@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
        return args -> {
            customerRepository.save(new Customer(null, "Medori42", 25f));
            customerRepository.save(new Customer(null, "John Doe", 30f));
            customerRepository.findAll().forEach(c -> {
                System.out.println("Result: " + c.getName());
            });
        };
    }
}
