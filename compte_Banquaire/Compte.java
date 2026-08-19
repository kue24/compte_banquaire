/**
 * La classe {@code compte} permet de representer un compte bancaire simple
 * <p> Compte est caractérisé par <br>
 * <ul>
 *     <li> titulaire (nom du proprietaire)</li>
 *     <li> solde (montant disponible dans le compte)</li>
 * </ul>
 * </p>
 * <p>Cette classe permet d'effectuer des operations de depot, retrait, transfert dans un compte
 * </p>
 * @author Elrefe
 * @version 1.0
 */
public class Compte {
    /** nom du titulaire du compte */

    private String titulaire;

    /** nom du solde du compte en FCFA */

    private double solde;
    /**
     * Constructeur de la classe {@code Compte}.
     * <p>
     *      Creer un constructeur compte bancaire avec un constructeur et un solde initial
     * </p>
     * @param titulaire : proprietaire du compte
     * @param solde : montant initiale lors de la creation du compte
     * @throws IllegalArgumentException si le titulaire est null ou vide ou si solde negatif
     */
    public Compte(String titulaire, double solde) {

        if (titulaire == null || titulaire.trim().isEmpty()){
            throw new IllegalArgumentException("Le titulaire ne peut pas etre vide ");
        }
        if (solde <= 0){
            throw new IllegalArgumentException("Le solde initial ne peut pas etre negatif ");
        }
        this.titulaire = titulaire;
        this.solde = solde;
    }
    /**
     * Retourne le nom du titulaire du compte
     *
     * @return le nom du titulaire
     */
    public String getTitulaire() {
        return titulaire;
    }
    /**
     * modifie le proprietaire du compte
     *
     * @param titulaire : Nouveau nom du titulaire du compte
     */
    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    /**
     * Retourne le solde actuel  du compte
     * @return le solde disponible
     */

    public double getSolde() {
        return solde;
    }

    /**
     *
     * @param solde : Nouveau solde du compte
     */

    public void setSolde(double solde) {
        this.solde = solde;
    }
    /**
     * Effectuer un depot sur le compte
     *
     * <p>
     *     le montant deposé est ajouté au solde du compte
     * </p>
     *
     * @param montant : le montant a deposé doit etre superieur a zero
     */
    public  void deposer(double montant){
        if (montant <= 0){
            throw new IllegalArgumentException("le montant doit etre superieur à 0");
        }

        solde += montant;
    }

    /**
     * Effectuer un retrait sur le compte
     *
     * <p>
     *     le montant retiré est soustrait au solde actuel du compte
     * </p>
     * @param montant : le montant retiré doit etre inferieur 0
     */
    public void retirer (double montant){
        if (montant > solde){
            throw new IllegalArgumentException("le montant de retrait doit etre inferieur au solde actuel  ");
        }
        solde -= montant;
    }

    /**
     * affiche le nom du titulaire et son solde actuel
     *
     * @return nom du titulaire  et son solde du compte
     */

    @Override
    public String toString() {
        return
                "Mr " + titulaire +
                ", votre solde est de : " + solde +
                " FCFA ";
    }
}
