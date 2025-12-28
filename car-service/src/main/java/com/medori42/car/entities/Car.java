package com.medori42.car.entities;

import jakarta.persistence.*;

/**
 * Entity representing a Car.
 *
 * @author Medori42
 */
@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;

    // Reference to the customer (stored locally)
    private Long customerId;

    // Not persisted: used to return (car + customer) in the response
    @Transient
    private Customer customer;

    public Car() {
    }

    public Car(Long id, String brand, String model, Long customerId) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.customerId = customerId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
