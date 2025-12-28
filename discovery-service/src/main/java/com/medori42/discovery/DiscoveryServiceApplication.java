package com.medori42.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Main application class for the Discovery Service (Eureka Server).
 * This service acts as a service registry for the microservices architecture.
 *
 * @author Medori42
 */
@EnableEurekaServer
@SpringBootApplication
public class DiscoveryServiceApplication {

    /**
     * The main method to start the Discovery Service.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServiceApplication.class, args);
    }

}
