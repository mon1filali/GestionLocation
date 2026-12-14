package model;

import enumeration.*;
import java.time.LocalDate;

public class ContratLocation {

    /**
     * Contrainte OCL : ContratDepuisReservationConfirmee
     * Expression :
     * context ContratLocation
     * inv ContratDepuisReservationConfirmee:
     *     self.reservation.etat = EtatReservation::CONFIRMEE
     *     or
     *     self.reservation.etat = EtatReservation::TRANSFORMEE_EN_CONTRAT
     */

    /**
     * Contrainte OCL : PaiementsNeDepassentPasTotal
     * Expression :
     * context ContratLocation
     * inv PaiementsNeDepassentPasTotal:
     *     self.paiements->collect(p | p.montant)->sum()
     *     <= self.montantTotal
     */

    /**
     * Contrainte OCL : ContratEnCoursSiTotalementPaye
     * Expression :
     * context ContratLocation
     * inv ContratEnCoursSiTotalementPaye:
     *     self.etat = EtatContrat::EN_COURS
     *     implies
     *     self.paiements->collect(p | p.montant)->sum()
     *     = self.montantTotal
     */

    /**
     * Contrainte OCL : AnnulationContratSansPaiement
     * Expression :
     * context ContratLocation
     * inv AnnulationContratSansPaiement:
     *     self.etat = EtatContrat::ANNULE
     *     implies
     *     self.paiements->isEmpty()
     */
    private String numeroContrat;
    private java.time.LocalDate dateEtablissement;
    private java.time.LocalDate dateDebutPrevue;
    private java.time.LocalDate dateFinPrevue;
    private double montantTotal;
    private EtatContrat etat;
    private Reservation reservation;
    private Retour retour;
    private java.util.List<Paiement> paiements = new java.util.ArrayList<>();

    public ContratLocation() { }

    public String getNumeroContrat() { return numeroContrat; }
    public void setNumeroContrat(String numeroContrat) { this.numeroContrat = numeroContrat; }

    public java.time.LocalDate getDateEtablissement() { return dateEtablissement; }
    public void setDateEtablissement(java.time.LocalDate dateEtablissement) { this.dateEtablissement = dateEtablissement; }

    public java.time.LocalDate getDateDebutPrevue() { return dateDebutPrevue; }
    public void setDateDebutPrevue(java.time.LocalDate dateDebutPrevue) { this.dateDebutPrevue = dateDebutPrevue; }

    public java.time.LocalDate getDateFinPrevue() { return dateFinPrevue; }
    public void setDateFinPrevue(java.time.LocalDate dateFinPrevue) { this.dateFinPrevue = dateFinPrevue; }

    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }

    public EtatContrat getEtat() { return etat; }
    public void setEtat(EtatContrat etat) { this.etat = etat; }

    public Reservation getReservation() { return reservation; }
    public void setReservation(Reservation reservation) { this.reservation = reservation; }

    public Retour getRetour() { return retour; }
    public void setRetour(Retour retour) { this.retour = retour; }

    public java.util.List<Paiement> getPaiements() { return paiements; }
    public void setPaiements(java.util.List<Paiement> paiements) { this.paiements = paiements; }

    public void creerContrat() {
    }

    public double consulterMontantTotal() {
        return 0.0;
    }

    public double calculerMontantPaye() {
        return 0.0;
    }

    public void changerEtat(EtatContrat etat) {
    }

    public boolean verifierEtatContrat() {
        return false;
    }

    public boolean verifierAbsenceRetour() {
        return false;
    }

}
