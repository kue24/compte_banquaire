public class Main {

    public static void main (String[] args){
        /**
         * Crée une nouvelle instance de la classe Compte
         * <p>
         *     les attributs de la nouvelle instance sont initialisés par defaut
         *     et la methode toString() permet de presenter un compte (nom titulaire et solde )
         * </p>
         */
        Compte compte1 = new Compte("ange",1000000000);
        System.out.println(compte1.toString());
    }
}
