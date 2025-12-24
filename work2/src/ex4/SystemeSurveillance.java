package ex4;

import java.util.ArrayList;
import java.util.List;

public class SystemeSurveillance implements SujetEvenement {

    private String nomSysteme;
    private List<ObservateurEvenement> observateurs;

    public SystemeSurveillance(String nomSysteme) {
        this.nomSysteme = nomSysteme;
        this.observateurs = new ArrayList<>();
    }

    @Override
    public void ajouterObservateur(ObservateurEvenement observateur) {
        observateurs.add(observateur);
        System.out.println("Observateur ajouté");
    }

    @Override
    public void retirerObservateur(ObservateurEvenement observateur) {
        observateurs.remove(observateur);
        System.out.println("Observateur retiré");
    }

    @Override
    public void notifierObservateurs(String evenement, Object donnees) {
        System.out.println("Notification des observateurs");
        for (ObservateurEvenement obs : observateurs) {
            obs.mettreAJour(evenement, donnees);
        }
    }
}
