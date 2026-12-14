package model;

import enumeration.*;
import java.time.LocalDate;

public class Retour {

    /**
     * Contrainte OCL : RetourPourContratEnCours
     * Expression :
     * context Retour
     * inv RetourPourContratEnCours:
     *     self.contrat.etat = EtatContrat::EN_COURS
     */

    /**
     * Contrainte OCL : RetourAvecAnomalie
     * Expression :
     * context Retour
     * inv RetourAvecAnomalie:
     *     self.etatVehiculeRetour = EtatVehiculeRetour::ANOMALIE
     *     implies
     *     self.contrat.reservation.vehicule.etat = EtatVehicule::EN_MAINTENANCE
     */
    private String numeroRetour;
    private java.time.LocalDate dateRetour;
    private String observations;
    private EtatVehiculeRetour etatVehiculeRetour;
    private ContratLocation contratLocation;

    public Retour() { }

    public String getNumeroRetour() { return numeroRetour; }
    public void setNumeroRetour(String numeroRetour) { this.numeroRetour = numeroRetour; }

    public java.time.LocalDate getDateRetour() { return dateRetour; }
    public void setDateRetour(java.time.LocalDate dateRetour) { this.dateRetour = dateRetour; }

    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }

    public EtatVehiculeRetour getEtatVehiculeRetour() { return etatVehiculeRetour; }
    public void setEtatVehiculeRetour(EtatVehiculeRetour etatVehiculeRetour) { this.etatVehiculeRetour = etatVehiculeRetour; }

    public ContratLocation getContratLocation() { return contratLocation; }
    public void setContratLocation(ContratLocation contratLocation) { this.contratLocation = contratLocation; }

    public Retour creerRetour(java.time.LocalDate dateRetour, EtatVehiculeRetour etatVehiculeRetour, String observations) {
        return null;
    }

}
