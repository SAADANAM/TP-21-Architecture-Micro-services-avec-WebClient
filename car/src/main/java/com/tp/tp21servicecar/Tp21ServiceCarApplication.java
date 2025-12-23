package com.tp.tp21servicecar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

// Main entry point for the Car microservice application
@EnableDiscoveryClient
@SpringBootApplication
public class Tp21ServiceCarApplication {

    public static void main(String[] arguments) {
        SpringApplication.run(Tp21ServiceCarApplication.class, arguments);
    }
}
