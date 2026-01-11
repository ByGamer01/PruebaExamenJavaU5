package com.example;

import java.util.*; // random

public class Ordinador extends Dispositiu implements Electric, Reparable {
    // Atributs
    private boolean esPortatil;
    private int aleatorio;
    private int aleatorio2;
    private boolean reparat;
    Random rd;

    public Ordinador(String client, String numSerie, boolean esPortatil, int aleatorio, int aleatorio2, boolean reparat) {
        super(client, numSerie);
        this.esPortatil = esPortatil;
        this.aleatorio = aleatorio;
        this.aleatorio2 = aleatorio2;

        this.reparat = reparat;
        rd = new Random();

        aleatorio = rd.nextInt(1, 11);// 1 y 10
        if (aleatorio <= 7) {
            this.reparat = false;
        } else {
            this.reparat = true;
        }
        aleatorio2 = rd.nextInt(0, 2); // 0 y 1

    }

    public boolean estaReparat() {
        return this.reparat;
    }

    public boolean teElectricitat() {
        if (aleatorio2 == 0) {
            return false;
        } else {
            return true;
        }
    }
    public void diagnosticar() {
        System.out.println("Iniciant diagnòstic del Ordinador...");
    }
    public void reparar() {
        System.out.println("L'ordinador encara està en reparació. Esperant...");
    }
    public void connectarCorrent() {
        System.out.println("Connectant corrent elèctrica...");
    }
    public boolean getReparat() {
        return this.reparat;
    }
    public boolean getEsPortatil() {
        return this.esPortatil;
    }
    public void setReparat(boolean reparat) {
        this.reparat = reparat;
    }
    public void setEsPortatil(boolean esPortatil) {
        this.esPortatil = esPortatil;
    }
    
    @Override
    public String getClient() {
        return this.client;
    }
    @Override
    public void setClient(String client) {
        this.client = client;
    }
    @Override
    public String getNumSerie() {
        return this.numSerie;
    }
    @Override
    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }
}
