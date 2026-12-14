package model;

import enumeration.*;
import java.time.LocalDate;

public class Maintenance {

    /**
     * Contrainte OCL : DatesMaintenanceValides
     * Expression :
     * context Maintenance
     * inv DatesMaintenanceValides:
     *     self.dateFin.oclIsUndefined()
     *     or
     *     self.dateDebut <= self.dateFin
     */

    /**
     * Contrainte OCL : PasDeMaintenanceSurVehiculeLoue
     * Expression :
     * context Maintenance
     * inv PasDeMaintenanceSurVehiculeLoue:
     *     self.vehicule.etat <> EtatVehicule::LOUE
     */

    /**
     * Contrainte OCL : UneSeuleMaintenanceEnCours
     * Expression :
     * context Maintenance
     * inv UneSeuleMaintenanceEnCours:
     *     self.etat = EtatMaintenance::EN_COURS
     *     implies
     *     Maintenance.allInstances()->forAll(m |
     *         m = self or
     *         m.vehicule <> self.vehicule or
     *         m.etat <> EtatMaintenance::EN_COURS
     *     )
     */

    /**
     * Contrainte OCL : VehiculeIndisponibleEnMaintenance
     * Expression :
     * context Maintenance
     * inv VehiculeIndisponibleEnMaintenance:
     *     self.etat = EtatMaintenance::EN_COURS
     *     implies
     *     self.vehicule.etat = EtatVehicule::EN_MAINTENANCE
     */
    private String numeroMaintenance;
    private java.time.LocalDate dateDebut;
    private java.time.LocalDate dateFin;
    private String motif;
    private String description;
    private double cout;
    private EtatMaintenance etat;
    private Vehicule vehicule;

    public Maintenance() { }

    public String getNumeroMaintenance() { return numeroMaintenance; }
    public void setNumeroMaintenance(String numeroMaintenance) { this.numeroMaintenance = numeroMaintenance; }

    public java.time.LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(java.time.LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public java.time.LocalDate getDateFin() { return dateFin; }
    public void setDateFin(java.time.LocalDate dateFin) { this.dateFin = dateFin; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getCout() { return cout; }
    public void setCout(double cout) { this.cout = cout; }

    public EtatMaintenance getEtat() { return etat; }
    public void setEtat(EtatMaintenance etat) { this.etat = etat; }

    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }

    public Maintenance creerMaintenance(java.time.LocalDate dateDebut, String motif, String description) {
        return null;
    }

}
