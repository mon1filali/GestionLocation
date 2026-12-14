package model;

import enumeration.*;
import java.time.LocalDate;

public class Reservation {

    /**
     * Contrainte OCL : DatesValides
     * Expression :
     * context Reservation
     * inv DatesValides:
     *     self.dateDebut < self.dateFin
     */

    /**
     * Contrainte OCL : VehiculeNonEnMaintenance
     * Expression :
     * context Reservation
     * inv VehiculeNonEnMaintenance:
     *     self.etat = EtatReservation::CONFIRMEE
     *     implies
     *     self.vehicule.etat <> EtatVehicule::EN_MAINTENANCE
     */

    /**
     * Contrainte OCL : PasDeChevauchementReservations
     * Expression :
     * context Reservation
     * inv PasDeChevauchementReservations:
     *     self.etat = EtatReservation::CONFIRMEE
     *     implies
     *     Reservation.allInstances()->forAll(r |
     *         r = self or
     *         r.etat <> EtatReservation::CONFIRMEE or
     *         r.vehicule <> self.vehicule or
     *         self.dateFin < r.dateDebut or
     *         r.dateFin < self.dateDebut
     *     )
     */

    /**
     * Contrainte OCL : PasDeConflitAvecLocation
     * Expression :
     * context Reservation
     * inv PasDeConflitAvecLocation:
     *     self.etat = EtatReservation::CONFIRMEE
     *     implies
     *     ContratLocation.allInstances()->forAll(c |
     *         c.etat <> EtatContrat::EN_COURS and
     *         c.etat <> EtatContrat::EN_ATTENTE_PAIEMENT
     *         or
     *         c.reservation.vehicule <> self.vehicule
     *         or
     *         c.dateFinPrevue < self.dateDebut
     *         or
     *         self.dateFin < c.dateDebutPrevue
     *     )
     */

    /**
     * Contrainte OCL : AssuranceValide
     * Expression :
     * context Reservation
     * inv AssuranceValide:
     *     self.assurances->one(a |
     *         a.type = TypeAssurance::BASE
     *     )
     *     and
     *     self.assurances->forAll(a |
     *         a.type = TypeAssurance::BASE or
     *         a.type = TypeAssurance::COMPLEMENTAIRE
     *     )
     *     and
     *     self.assurances->select(a |
     *         a.type = TypeAssurance::COMPLEMENTAIRE
     *     )->size() <= 1
     */

    /**
     * Contrainte OCL : AnnulationSansContrat
     * Expression :
     * context Reservation
     * inv AnnulationSansContrat:
     *     self.etat = EtatReservation::ANNULEE
     *     implies
     *     self.contrat.oclIsUndefined()
     */
    private String numeroReservation;
    private java.time.LocalDate dateReservation;
    private java.time.LocalDate dateDebut;
    private java.time.LocalDate dateFin;
    private double montantEstime;
    private EtatReservation etat;
    private Client client;
    private java.util.List<Assurance> assurances = new java.util.ArrayList<>();
    private ContratLocation contratLocation;
    private Vehicule vehicule;

    public Reservation() { }

    public String getNumeroReservation() { return numeroReservation; }
    public void setNumeroReservation(String numeroReservation) { this.numeroReservation = numeroReservation; }

    public java.time.LocalDate getDateReservation() { return dateReservation; }
    public void setDateReservation(java.time.LocalDate dateReservation) { this.dateReservation = dateReservation; }

    public java.time.LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(java.time.LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public java.time.LocalDate getDateFin() { return dateFin; }
    public void setDateFin(java.time.LocalDate dateFin) { this.dateFin = dateFin; }

    public double getMontantEstime() { return montantEstime; }
    public void setMontantEstime(double montantEstime) { this.montantEstime = montantEstime; }

    public EtatReservation getEtat() { return etat; }
    public void setEtat(EtatReservation etat) { this.etat = etat; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public java.util.List<Assurance> getAssurances() { return assurances; }
    public void setAssurances(java.util.List<Assurance> assurances) { this.assurances = assurances; }

    public ContratLocation getContratLocation() { return contratLocation; }
    public void setContratLocation(ContratLocation contratLocation) { this.contratLocation = contratLocation; }

    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }

    public boolean verifierDates(java.time.LocalDate dateDebut, java.time.LocalDate dateFin) {
        return false;
    }

    public double calculerMontantEstime() {
        return 0.0;
    }

    public void enregistrerReservation() {
    }

    public boolean verifierEtatReservation() {
        return false;
    }

    public Reservation consulterDetailsReservation() {
        return null;
    }

}
