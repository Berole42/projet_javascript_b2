public class Trapeze{
    private double grandeBase;
    private double petiteBase;
    private double hauteur;
    private double hypotenuse;
    

    //constructeur
    public Trapeze(){
     grandeBase = 0;
     petiteBase = 0;
     hauteur = 0;
     hypotenuse = 0;
    }

    //constructeur d'initialisation
    public Trapeze(double grandeBase, double petiteBase, double hauteur, double hypotenuse){
        this.grandeBase = grandeBase;
        this.petiteBase = petiteBase;
        this.hauteur = hauteur;
        this.hypotenuse = hypotenuse;
    }
    //methode d'affichage
    public void afficher(){
        System.out.println("Grande base: " + grandeBase);
        System.out.println("Petite base: " + petiteBase);
        System.out.println("Hauteur: " + hauteur);
        System.out.println("Hypotenuse: " + hypotenuse);
    }

    //autre methode

     //calcul du périmètre
    public double perimetre(){
        return grandeBase + petiteBase + hauteur + hypotenuse;
    }
    //calcul de l'aire
    public double surface(){
        return ((grandeBase + petiteBase) * hauteur) / 2;
    }
    //affichage des informations du trapèze
    

}
   