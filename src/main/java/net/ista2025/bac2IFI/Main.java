package net.ista2025.bac2IFI;

import java.time.LocalDate;

enum StatutFacture{
    NON_PAYEE,
    PARTIELLE,
    PAYEE
}
enum StatutPaiment{
    INITIE, EN_ATTENTE, TERMINE, ECHEC
}
//1. creation la classe
 class Etudiant{
     //2. creer les atribut
    private static int numeroOrdre;
    private static String matricule;
    private static String nomcomplet;
    private static String numeroTelephone;
    private static  String promotion;
    private static String filiere;

    //3. creer le constructeur
    public Etudiant(int numeroOrdre, String matricule,String nomcomplet,String numeroTelephone,String promotion,String filiere ){
        this.numeroOrdre = numeroOrdre;
        this.matricule = matricule;
        this.nomcomplet = nomcomplet;
        this.numeroTelephone = numeroTelephone;
        this.promotion = promotion;
        this.filiere = filiere;
    }
    //4. creer les getters et setters
    int getNumeroOrdre(){
        return numeroOrdre = numeroOrdre;
    }
    public void setNumeroOrdre() {
        this.numeroOrdre = numeroOrdre;
    }
    String getMatricule(){
        return matricule = matricule;
    }
    public void setMatricule(){
        this.matricule = matricule;

    }
    String getNomcomplet(){
        return nomcomplet = nomcomplet;
    }
    public void setNomcomplet(){
        this.nomcomplet = nomcomplet;
    }
    String getNumeroTelephone(){
        return numeroTelephone = numeroTelephone;
    }
    public void setNumeroTelephone(){
        this.numeroTelephone = numeroTelephone;
    }
    String getPromotion(){
        return promotion = promotion;
    }
    public void setPromotion(){
        this.promotion = promotion;
    }
    String getFiliere(){
        return filiere = filiere;
    }
    public void setFiliere(){
        this.filiere = filiere;
    }

}

class Facture{
     private static String id;
     private static String periode;
     private static double montantTotal;
     private static double montantPayer;
     private static StatutFacture statut;
     private static String etudiantId;

     public Facture(String id,String periode, double montantTotal, double montantPayer, String statut){
         this.id = id;
         this.periode = periode;
         this.montantTotal = montantTotal;
         this.montantPayer = 0;
         this.statut = StatutFacture.NON_PAYEE;
         this.etudiantId = etudiantId;
     }
     String getId(){
         return id;
     }
     public void setId(String id){
         this.id = id;
     }
     String getPeriode(){
         return periode = periode;

     }
     public void setPeriode(String periode){
         this.periode = periode;
     }
     double getMontantTotal(){
        return montantTotal;
    }
     public void setMontantTotal(double montantTotal) {
         this.montantTotal = montantTotal;
     }

     double getMontantPayer() {
        return montantPayer;
    }
    public void setMontantPayer(double montantPayer){
         this.montantPayer = montantPayer;
    }
    StatutFacture getStatut(){
         return statut;
    }
    public void setStatut(StatutFacture statut){
         this.statut = statut;
    }
    String getEtudiantId(){
         return etudiantId;
    }
    public void setEtudiantId(String etudiantId){
         this.etudiantId = etudiantId;
    }
    public void appliquepaiement(double montant){
         this.montantPayer += montant;
         if(montant <= 0){
             this.statut = StatutFacture.NON_PAYEE;
         }
         else if (montant < montantTotal){
             this.statut = StatutFacture.PARTIELLE;

         }else {
             statut = StatutFacture.PAYEE;
         }
    }
}class paiment{
    private static String id;
    private static LocalDate date;
    private static double montant;
    private static String methode;
    private static StatutPaiment statut;
    private static String referenceprovider;
    private static String factureid;
 public paiment(String id, LocalDate date, double montant,String methode,String referenceprovider, String factureid){
     this.id = id;
     this.date = date;
     this.montant = montant;
     this.methode = methode;
     this.statut = StatutPaiment.INITIE;
     this.referenceprovider = referenceprovider;
     this.factureid = factureid;

 }

    public static String getId() {
        return id;
    }

    public static void setId(String id) {
        paiment.id = id;
    }

    public static LocalDate getDate() {
        return date;
    }

    public static void setDate(LocalDate date) {
        paiment.date = date;
    }

    public static double getMontant() {
        return montant;
    }

    public static void setMontant(double montant) {
        paiment.montant = montant;
    }

    public static String getMethode() {
        return methode;
    }

    public static void setMethode(String methode) {
        paiment.methode = methode;
    }

    public static StatutPaiment getStatut() {
        return statut;
    }

    public static void setStatut(StatutPaiment statut) {
        paiment.statut = statut;
    }

    public static String getReferenceprovider() {
        return referenceprovider;
    }

    public static void setReferenceprovider(String referenceprovider) {
        paiment.referenceprovider = referenceprovider;
    }

    public static String getFactureid() {
        return factureid;
    }

    public static void setFactureid(String factureid) {
        paiment.factureid = factureid;
    }
    class PaiementRequest{
        private static String paiementId;
        private static double montant;
        private static String compte;

        public PaiementRequest(String paiementId, double montant,String compte){
            PaiementRequest.paiementId = paiementId;
            PaiementRequest.montant = montant;
            PaiementRequest.compte = compte;
        }

        public static String getPaiementId() {
            return paiementId;
        }

        public static double getMontant() {
            return montant;
        }

        public static String getCompte() {
            return compte;
        }
    }
}
class PaiementResult{
    private static StatutPaiment statut;
    private static String reference;

    public PaiementResult(StatutPaiment statut, String reference){
        PaiementResult.reference = reference;
        PaiementResult.statut = StatutPaiment.INITIE;
    }

    public static StatutPaiment getStatut() {
        return statut;
    }

    public static String getReference() {
        return reference;
    }
}

public class Main {
    static void main() {

        }
}