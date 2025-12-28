package com.medori42.customer.repositories;

import com.medori42.customer.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Customer entity operations.
 *
 * @author Medori42
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
