package com.garage;

public class GarageTest {

    public static void main(String[] args) {

        Vehicule v1 = new Voiture("Peugeot", "308", 2022, 5);
        Vehicule v2 = new Moto("Yamaha", "R1", 2021, 1000);

        v1.afficherDetails();
        v2.afficherDetails();
    }
}
