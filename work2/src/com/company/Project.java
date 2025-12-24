package com.company;

public class Project {

    private String nomProjet;
    private Developer[] equipe;
    private int nombreDeveloppeurs;

    public Project(String nomProjet) {
        this.nomProjet = nomProjet;
        this.equipe = new Developer[5];
        this.nombreDeveloppeurs = 0;
    }

    public void ajouterDeveloppeur(Developer dev) {
        if (nombreDeveloppeurs < equipe.length) {
            equipe[nombreDeveloppeurs] = dev;
            nombreDeveloppeurs++;
        }
    }

    public void afficherEquipe() {
        System.out.println("Projet : " + nomProjet);
        for (int i = 0; i < nombreDeveloppeurs; i++) {
            System.out.println(equipe[i].getNom());
        }
    }
}
