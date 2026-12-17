class compteBancaire{
    private String titulaire;
    private double solde;

    compteBancaire(String titulaire){
        this.titulaire=titulaire;
        this.solde = 0;
    }

    public double getSolde(){
        return solde;
    }

    public String getTitulaire(){
        return titulaire;
    }

    public void deposer (double montant){
        if (montant>0) this.solde = this.solde + montant;
        else System.out.println(montant + "$ n'est pas un montant valide.");
        
    }

    public void retirer (double montant){
        if ((this.solde - montant) >=0) this.solde = this.solde - montant;
        else System.out.println("fond insuffisant");
    }

}
public class Exercice3{
    public static void main(String[]args){
        compteBancaire compte = new compteBancaire("Lea");
        compte.deposer(100);
        compte.deposer(-50);
        compte.retirer(30);
        compte.retirer(500);
        System.out.println(compte.getTitulaire() + " a " + compte.getSolde() + "$");
    }
}