package com.example;

import java.util.Random;

public class Mobil extends Dispositiu implements Reparable, Electric {

    // Atributs
    private int aleatorio;
    private int aleatorio2;
    private boolean reparat;
    Random rd;

    public Mobil(String client, String numSerie, int aleatorio, int aleatorio2, boolean reparat) {
        super(client, numSerie);

        this.aleatorio = aleatorio;
        this.aleatorio2 = aleatorio2;

        this.reparat = reparat;
        rd = new Random();

        aleatorio = rd.nextInt(1, 11);// 1 y 10
        if (aleatorio <= 3) { // 30 %
            this.reparat = false;
        } else {
            this.reparat = true;
        }
        aleatorio2 = rd.nextInt(0, 2); // 0 y 1 // 50% booleano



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
        System.out.println("Iniciant diagnòstic del Mobil...");
    }
    public void reparar() {
        System.out.println("El mobil encara està en reparació. Esperant...");
    }
    public void connectarCorrent() {
        System.out.println("Connectant corrent elèctrica...");
    }
    public boolean getReparat() {
        return this.reparat;
    }
    public void setReparat(boolean reparat) {
        this.reparat = reparat;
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
