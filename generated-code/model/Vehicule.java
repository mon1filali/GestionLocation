package model;

import enumeration.*;
import java.time.LocalDate;

public class Vehicule {
    private String numeroIdentification;
    private String numeroImmatriculation;
    private String marque;
    private String modele;
    private int anneeFabrication;
    private EtatVehicule etat;
    private Categorie categorie;
    private java.util.List<Reservation> reservations = new java.util.ArrayList<>();
    private java.util.List<Maintenance> maintenances = new java.util.ArrayList<>();

    public Vehicule() { }

    public String getNumeroIdentification() { return numeroIdentification; }
    public void setNumeroIdentification(String numeroIdentification) { this.numeroIdentification = numeroIdentification; }

    public String getNumeroImmatriculation() { return numeroImmatriculation; }
    public void setNumeroImmatriculation(String numeroImmatriculation) { this.numeroImmatriculation = numeroImmatriculation; }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }

    public int getAnneeFabrication() { return anneeFabrication; }
    public void setAnneeFabrication(int anneeFabrication) { this.anneeFabrication = anneeFabrication; }

    public EtatVehicule getEtat() { return etat; }
    public void setEtat(EtatVehicule etat) { this.etat = etat; }

    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }

    public java.util.List<Reservation> getReservations() { return reservations; }
    public void setReservations(java.util.List<Reservation> reservations) { this.reservations = reservations; }

    public java.util.List<Maintenance> getMaintenances() { return maintenances; }
    public void setMaintenances(java.util.List<Maintenance> maintenances) { this.maintenances = maintenances; }

    public boolean verifierDisponibilite(java.time.LocalDate dateDebut, java.time.LocalDate dateFin) {
        return false;
    }

    public boolean verifierReservationsExistantes() {
        return false;
    }

    public void changerEtat(EtatVehicule etat) {
    }

}
