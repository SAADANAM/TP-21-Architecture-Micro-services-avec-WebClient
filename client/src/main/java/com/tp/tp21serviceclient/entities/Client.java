package com.tp.tp21serviceclient.entities;

import jakarta.persistence.*;

// Entity class representing a client in the system
@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private Float age;

    public Client() {
        // Empty constructor required by JPA/Hibernate
    }

    public Client(Long clientId, String clientNom, Float clientAge) {
        this.id = clientId;
        this.nom = clientNom;
        this.age = clientAge;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Float getAge() {
        return age;
    }

    public void setAge(Float age) {
        this.age = age;
    }
}