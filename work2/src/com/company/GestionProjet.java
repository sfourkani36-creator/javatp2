package com.company;

public class GestionProjet {

    public static void main(String[] args) {

        Developer d1 = new Developer("Ali");
        Developer d2 = new Developer("Sara");
        Developer d3 = new Developer("Youssef");

        Project projet = new Project("Application Java");

        projet.ajouterDeveloppeur(d1);
        projet.ajouterDeveloppeur(d2);
        projet.ajouterDeveloppeur(d3);

        projet.afficherEquipe();
    }
}
