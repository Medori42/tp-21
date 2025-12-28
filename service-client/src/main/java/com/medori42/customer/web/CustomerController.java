package com.medori42.customer.web;

import com.medori42.customer.entities.Customer;
import com.medori42.customer.repositories.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Customers.
 *
 * @author Medori42
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    /**
     * Get all customers.
     *
     * @return list of all customers
     */
    @GetMapping
    public List<Customer> findAll() {
        return repository.findAll();
    }

    /**
     * Get customer by ID.
     *
     * @param id customer ID
     * @return the customer if found, null otherwise
     */
    @GetMapping("/{id}")
    public Customer findById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Save a new customer.
     *
     * @param customer the customer to save
     * @return the saved customer
     */
    @PostMapping
    public Customer save(@RequestBody Customer customer) {
        return repository.save(customer);
    }
}
