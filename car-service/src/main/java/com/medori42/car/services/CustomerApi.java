package com.medori42.car.services;

import com.medori42.car.entities.Customer;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Service to interact with the Customer Service via WebClient.
 *
 * @author Medori42
 */
@Service
public class CustomerApi {
    private final WebClient.Builder builder;

    public CustomerApi(WebClient.Builder builder) {
        this.builder = builder;
    }

    /**
     * Find a customer by ID from the Customer Service.
     *
     * @param id the customer ID
     * @return the customer details
     */
    public Customer findCustomerById(Long id) {
        return builder.build()
                .get()
                .uri("http://customer-service/api/customers/" + id)
                .retrieve()
                .bodyToMono(Customer.class)
                .block();
    }
}
