package com.medori42.car.repositories;

import com.medori42.car.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository interface for Car entity operations.
 *
 * @author Medori42
 */
public interface CarRepository extends JpaRepository<Car, Long> {
    /**
     * Find cars by customer ID.
     *
     * @param customerId the customer ID
     * @return list of cars belonging to the customer
     */
    List<Car> findByCustomerId(Long customerId);
}
