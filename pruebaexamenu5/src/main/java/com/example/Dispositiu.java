package com.example;

public class Dispositiu {
    // Atributs
    protected String client;
    protected String numSerie;

    // Constructor
    public Dispositiu(String client, String numSerie) {
        this.client = client;
        this.numSerie = numSerie;

    }

    // Getters/Setters
    public String getClient() {
        return this.client;
    }
    public void setClient(String client) {
        this.client = client;
    }
    public String getNumSerie() {
        return this.numSerie;
    }
    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }
}
