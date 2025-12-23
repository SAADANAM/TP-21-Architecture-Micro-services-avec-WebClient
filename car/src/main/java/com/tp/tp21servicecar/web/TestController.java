package com.tp.tp21servicecar.web;

import com.tp.tp21servicecar.entities.Client;
import com.tp.tp21servicecar.services.ClientApi;
import org.springframework.web.bind.annotation.*;

// REST controller for testing client service communication
@RestController
@RequestMapping("/api/test")
public class TestController {

    private final ClientApi clientApiService;

    public TestController(ClientApi apiService) {
        this.clientApiService = apiService;
    }

    @GetMapping("/client/{id}")
    public Client testClient(@PathVariable Long id) {
        return clientApiService.findClientById(id);
    }
}