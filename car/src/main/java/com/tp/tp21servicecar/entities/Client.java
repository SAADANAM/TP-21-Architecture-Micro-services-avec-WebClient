package com.tp.tp21servicecar.entities;

// Data transfer object representing a client
public class Client {

    private Long id;
    private String nom;
    private Float age;

    public Client() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long clientId) {
        this.id = clientId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String clientNom) {
        this.nom = clientNom;
    }

    public Float getAge() {
        return age;
    }

    public void setAge(Float clientAge) {
        this.age = clientAge;
    }
}