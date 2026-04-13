public class test {
    public static void main(String[] args) {
        // //System.out.println("Hello, World!");

        // //creation d'objet
        // Trapeze t1 = new Trapeze();
        // Trapeze t2 = new Trapeze(4, 2, 6, 3);

        // //calcul du perimetre
        // double p = t2.perimetre();
        // System.out.println("perimetre = "+p);
        // t2.afficher();
        // //calcul de l'aire

        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5, 3);

        //System.out.println("surface : "+r1.surface());
        //System.out.println("surface : "+r2.surface());
        System.out.println("surface : "+r1.surface());
        System.out.println("surface : "+r2.surface());
        r1.afficher();
        r2.afficher();
    }
}