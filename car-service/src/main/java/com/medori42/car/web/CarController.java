package com.medori42.car.web;

import com.medori42.car.services.CustomerApi;
import com.medori42.car.repositories.CarRepository;
import com.medori42.car.entities.Car;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Cars.
 *
 * @author Medori42
 */
@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarRepository repo;
    private final CustomerApi customerApi;

    public CarController(CarRepository repo, CustomerApi customerApi) {
        this.repo = repo;
        this.customerApi = customerApi;
    }

    /**
     * Save a new car.
     *
     * @param car the car to save
     * @return the saved car
     */
    @PostMapping
    public Car save(@RequestBody Car car) {
        return repo.save(car);
    }

    /**
     * Get all cars, enriched with customer details.
     *
     * @return list of cars
     */
    @GetMapping
    public List<Car> findAll() {
        List<Car> cars = repo.findAll();

        // Enrich: retrieve customer for each car
        for (Car car : cars) {
            if (car.getCustomerId() != null) {
                car.setCustomer(customerApi.findCustomerById(car.getCustomerId()));
            }
        }
        return cars;
    }

    /**
     * Get cars by customer ID.
     *
     * @param customerId the customer ID
     * @return list of cars for the customer
     */
    @GetMapping("/byCustomer/{customerId}")
    public List<Car> findByCustomer(@PathVariable Long customerId) {
        List<Car> cars = repo.findByCustomerId(customerId);

        // Same customer for all cars of this customerId
        for (Car car : cars) {
            car.setCustomer(customerApi.findCustomerById(customerId));
        }
        return cars;
    }
}
