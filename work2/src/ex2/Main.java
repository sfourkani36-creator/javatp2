package ex2;

public class Main {

    public static void main(String[] args) {

        Forme[] formes = {
                new Cercle(3),
                new Rectangle(4, 5)
        };

        for (Forme f : formes) {
            f.afficherType();
            System.out.println(f.calculerAire());

            if (f instanceof Cercle) {
                System.out.println(((Cercle) f).getRayon());
            } else if (f instanceof Rectangle) {
                Rectangle r = (Rectangle) f;
                System.out.println(r.getLongueur() + " " + r.getLargeur());
            }
        }

        testerCast();
    }

    public static void testerCast() {

        Forme f = new Cercle(2);

        if (f instanceof Cercle) {
            Cercle c = (Cercle) f;
            System.out.println("Downcast réussi");
        }
    }
}
