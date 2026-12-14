package model;

import enumeration.*;
import java.time.LocalDate;

public class Client {
    private String numeroClient;
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private String email;
    private String numeroPermisConduire;
    private java.util.List<Reservation> reservations = new java.util.ArrayList<>();

    public Client() { }

    public String getNumeroClient() { return numeroClient; }
    public void setNumeroClient(String numeroClient) { this.numeroClient = numeroClient; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNumeroPermisConduire() { return numeroPermisConduire; }
    public void setNumeroPermisConduire(String numeroPermisConduire) { this.numeroPermisConduire = numeroPermisConduire; }

    public java.util.List<Reservation> getReservations() { return reservations; }
    public void setReservations(java.util.List<Reservation> reservations) { this.reservations = reservations; }

    public boolean verifierClient(String numeroClient) {
        return false;
    }

}
