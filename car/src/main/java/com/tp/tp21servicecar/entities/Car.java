package com.tp.tp21servicecar.entities;

import jakarta.persistence.*;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marque;
    private String modele;

    // Client identifier stored locally
    private Long clientId;

    // Not persisted: used to return (car + client) in response
    @Transient
    private Client client;

    public Car() {
    }

    public Car(Long carId, String carMarque, String carModele, Long carClientId) {
        this.id = carId;
        this.marque = carMarque;
        this.modele = carModele;
        this.clientId = carClientId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}