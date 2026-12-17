class chien{
    String nom;
    String race;
    int age;
    void aboyer(){
        System.out.println(this.nom + " dit : miaouuuuuu!");
    }

    void sePresenter(){
        System.out.println ("Yo moi c " + this.nom + " je suis un " + this.race + " et j'ai " + this.age + " ans");
    }
}


public class Exercice1{

public static void main(String[] args){
        
        chien chien1 = new chien();
        chien1.nom="Rex";
        chien1.race="chatwawa";
        chien1.age=12;

        chien1.aboyer();
        chien1.sePresenter();
        
        
        chien chien2 = new chien();
        chien2.nom="Romero";
        chien2.race="tresbeau";
        chien2.age=20;

        chien2.aboyer();
        chien2.sePresenter();
        

    }
}