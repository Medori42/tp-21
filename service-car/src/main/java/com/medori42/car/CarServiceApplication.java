package com.medori42.car;

import com.medori42.car.entities.Car;
import com.medori42.car.repositories.CarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Main application class for the Car Service.
 *
 * @author Medori42
 */
@SpringBootApplication
public class CarServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CarRepository carRepository) {
        return args -> {
            carRepository.save(new Car(null, "Toyota", "Corolla", 1L));
            carRepository.save(new Car(null, "BMW", "X5", 2L));
            carRepository.save(new Car(null, "Renault", "Clio", 1L));
        };
    }
}
