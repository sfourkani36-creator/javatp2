package ex4;

public class TestSystemeNotification {

    public static void main(String[] args) {

        Utilisateur alice = new Utilisateur("Alice", "alice@example.com");
        Utilisateur bob = new Utilisateur("Bob", "bob@example.com");

        ServiceNotification emailService = new ServiceNotification("EmailSender");
        ServiceNotification smsService = new ServiceNotification("SMSSender");

        SystemeSurveillance systeme = new SystemeSurveillance("SystemeSecuritePrincipale");

        systeme.ajouterObservateur(emailService);
        systeme.ajouterObservateur(smsService);

        systeme.notifierObservateurs("alerteCritique", alice);
        systeme.notifierObservateurs("nouvelleCommande", bob);
    }
}
