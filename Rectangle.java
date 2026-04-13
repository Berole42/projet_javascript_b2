public class Rectangle extends Trapeze{

    //pas d'attribut car la longueur est la grande base et la largeur est la hauteur

    //constructeur
    public Rectangle(){
        super();//fait appel au constructeur sans parametre de la classe trapeze
    }
    public Rectangle(double longueur, double largeur){
        super(longueur, longueur, largeur, largeur );//appel du constructeur de 4 parametres
    }
    
}