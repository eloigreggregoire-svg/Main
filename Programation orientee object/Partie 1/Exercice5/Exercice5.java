package Exercice5;
class personnage{
    protected String nom;
    protected int pointsDeVie;

    personnage (String nom, int pointsDeVie){
        this.nom = nom;
        this.pointsDeVie = pointsDeVie;
    }

    public void sePresenter() {
        System.out.println("je suis "+nom+" et j'ai "+pointsDeVie+" pv");
    }

    public void subirDegats(int degats){
        if ((this.pointsDeVie - degats) >=0) pointsDeVie=pointsDeVie - degats;
        else pointsDeVie=0;
    }

    public boolean estVivant(){
        return (pointsDeVie>0);
    }
}


class gerrier extends personnage{
    int force;
        
    gerrier (String nom, int force){
        super(nom,150);
        this.force=force;
    }
    public void coupDEpee (){
        System.out.println(nom + " a donner un coup d'epe");
    }
    @Override
    public void sePresenter() {
        super.sePresenter();
        System.out.println("Ma force est de " + force + ".");
    }
}

class Mage extends personnage{
    int mana;

    Mage(String nom){
        super(nom,80);
        mana = 100;
    }

    public void lancerSort(){
        System.out.println(nom+ " lance une boulle de feux");
        mana= mana- 20;
    }
    @Override
    public void sePresenter() {
        super.sePresenter();
        System.out.println("J'ai "+ mana + " points de mana");
    }
}

public class Exercice5 {
    public static void main (String[]args){
        gerrier g = new gerrier ("Aria",20);
        Mage m = new Mage ("Merlin");

        g.sePresenter();
        g.coupDEpee();
        m.sePresenter();
        m.lancerSort();
    }
}
