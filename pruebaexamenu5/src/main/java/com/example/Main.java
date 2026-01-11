package com.example;

public class Main {
    public static void main(String[] args) {
        
       Dispositiu dis = new Dispositiu("Joan", "49485ABC");
       Ordinador ord = new Ordinador("Joan", "49485ABC", true, 0, 0, false);
       Mobil mob = new Mobil("Laura", "8439483", 0, 0, false);


        System.out.println("Benvingut al servei tècnic 2026.");
        System.out.println("Dispositiu registrat: " + "Ordinador del client " + ord.getClient());
        System.out.println("Dispositiu registrat: "+ "Mòbil de la clienta " + mob.getClient());

        ord.diagnosticar();
        mob.diagnosticar();
       
        System.out.println("Estat actual del servei:");
        while(mob.estaReparat() && ord.estaReparat() == false ) {
            ord = new Ordinador("Joan", "49485ABC", false, 0, 0, false);
            mob = new Mobil("Laura", "8439483", 0, 0, false);
            ord.reparar();
            mob.reparar();
        }
        System.out.println("Tots els dispositius estan reparats!");
        System.out.println("Reparació finalitzada de l'ordinador." + ord.getEsPortatil());
        System.out.println("Reparació finalitzada del mobil.");
        System.out.println("Dispositius entregats als clients.");
        
        
    }
}