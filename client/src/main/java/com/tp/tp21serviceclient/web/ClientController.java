package com.tp.tp21serviceclient.web;

import com.tp.tp21serviceclient.entities.Client;
import com.tp.tp21serviceclient.repositories.ClientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST controller exposing client management endpoints
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientRepository clientRepo;

    public ClientController(ClientRepository repository) {
        this.clientRepo = repository;
    }

    @GetMapping
    public List<Client> findAll() {
        return clientRepo.findAll();
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
        return clientRepo.findById(id).orElse(null);
    }

    @PostMapping
    public Client save(@RequestBody Client clientData) {
        return clientRepo.save(clientData);
    }
}