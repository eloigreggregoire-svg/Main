package Exercice7;
class Personnage {




    protected String nom;
    protected int pointsDeVie;




    public Personnage(String nom, int pointsDeVie) {
        this.nom = nom;
        this.pointsDeVie = pointsDeVie;
    }

    public void sePresenter() {
        System.out.println("Je suis " + nom
            + " et j'ai " + pointsDeVie + " PV.");
    }

    public void subirDegats(int degats) {
        pointsDeVie -= degats;

        if (pointsDeVie < 0) {
            pointsDeVie = 0;
        }
    }

    public boolean estVivant() {
        return pointsDeVie > 0;
    }

    public void attaquer(Personnage cible) {
        System.out.println(nom + " attaque "
            + cible.nom + "!");

        cible.subirDegats(10);
    }
}





class Guerrier extends Personnage {

    private int force;

    public Guerrier(String nom, int force) {



        super(nom, 150);

        this.force = force;
    }

    public void coupDEpee() {


        System.out.println(nom

            + " donne un coup d'épée!");

    }

    @Override
    public void sePresenter() {


        super.sePresenter();

        System.out.println("Ma force est de "
            + force + ".");


    }

    @Override
    public void attaquer(Personnage cible) {



        System.out.println(nom + " frappe "


            + cible.nom + " avec son épée! ("


            + force + " dégâts)");

        cible.subirDegats(force);
    }
}


class Mage extends Personnage {

    private int mana;

    public Mage(String nom) {


        super(nom, 80);

        this.mana = 100;
    }

    public void lancerSort() {

        if (mana >= 20) {

            System.out.println(nom

                + " lance une boule de feu!");


            mana -= 20;

        } else {
            System.out.println("Mana insuffisant!");
            
        }

    }

    @Override
    public void sePresenter() {
        super.sePresenter();

        System.out.println("J'ai " + mana
            + " points de mana.");
    }

    @Override
    public void attaquer(Personnage cible) {

        if (mana >= 20) {

            System.out.println(nom
                + " lance une boule de feu sur "
                + cible.nom + "! (30 dégâts)");

            cible.subirDegats(30);

            mana -= 20;

        } else {

            super.attaquer(cible);
        }
    }
}


public class Exercice7 {

    public static void main(String[] args) {

        Personnage g = new Guerrier("Aria", 20);
        Personnage m = new Mage("Merlin");

        int tour = 1;

        while (g.estVivant() && m.estVivant()) {

            System.out.println("--- Tour "
                + tour + " ---");

            g.attaquer(m);

            System.out.println(m.nom + " : "
                + m.pointsDeVie + " PV");

            if (m.estVivant()) {

                m.attaquer(g);

                System.out.println(g.nom + " : "
                    + g.pointsDeVie + " PV");
            }

            tour++;
        }

        if (g.estVivant()) {

            System.out.println(g.nom
                + " remporte le combat!");

        } else {

            System.out.println(m.nom
                + " remporte le combat!");
        }
    }
}