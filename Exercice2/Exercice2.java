class Chien{
    String nom;
    String race;
    int age;
    Chien (String nom , String race, int age){
        this.nom = nom;
        this.race = race;
        this.age=age;
        System.out.println("A dog has just appeared. Catch it to complete the quest.");
    }
    void aboyer(){
        System.out.println(this.nom + " dit : miaouuuuuu!");
    }

    void sePresenter(){
        System.out.println ("Yo moi c " + this.nom + " je suis un " + this.race + " et j'ai " + this.age + " ans");
    }
}


public class Exercice2{

public static void main(String[] args){
        
        Chien chien1 = new Chien("Rex","chatwawa",12);
        chien1.aboyer();
        chien1.sePresenter();
        Chien chien2 = new Chien("Romeo","tresbeau",20);
        chien2.aboyer();
        chien2.sePresenter();
        

    }
}
