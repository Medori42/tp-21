package com.medori42.car.entities;

/**
 * DTO representing a Customer (from Customer Service).
 *
 * @author Medori42
 */
public class Customer {
    private Long id;
    private String name;
    private Float age;

    public Customer() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Float getAge() {
        return age;
    }

    public void setAge(Float age) {
        this.age = age;
    }
}
