package Exercice6;
class Appareil{
    protected String nom;
    Appareil(String nom) {
        this.nom = nom;
    }


    public void allumer(){
        System.out.println("L'appareil s'allume");
    }

    public void etindre(){
        System.out.println("L'appareil s'allume");
    }

}

class Television extends Appareil{
    Television(String nom) {
        super(nom);
    }
    @Override
    public void allumer(){
        super.allumer();
        System.out.println("📺 La tele affiche la chaine 1");
    }
}

class ConsoleDeJeux extends Appareil{
    ConsoleDeJeux(String nom) {
        super(nom);
    }
    @Override
    public void allumer(){
        super.allumer();
        System.out.println("La console joue la musique de demmarage");
    }
}

class Lumiere extends Appareil{
    Lumiere(String nom) {
        super(nom);
    }
    @Override
    public void allumer(){
        super.allumer();
        System.out.println("La piece s'eclaire");
    }
}

public class Exercice7 {
    public static void main (String[]args){
        Appareil[] maison = {
            new Television("Salon"),
            new ConsoleDeJeux("Chambre"),
            new Lumiere("Cuisine")
        };

        for (Appareil a : maison) {
            a.allumer();
        }
    }
}
