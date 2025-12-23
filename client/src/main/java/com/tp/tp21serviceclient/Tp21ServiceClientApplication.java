package com.tp.tp21serviceclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

// Main entry point for the Client microservice application
@EnableDiscoveryClient
@SpringBootApplication
public class Tp21ServiceClientApplication {

    public static void main(String[] arguments) {
        SpringApplication.run(Tp21ServiceClientApplication.class, arguments);
    }
}
