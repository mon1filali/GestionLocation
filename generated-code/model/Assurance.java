package model;

import enumeration.*;
import java.time.LocalDate;

public class Assurance {
    private String code;
    private String nom;
    private String description;
    private double coutJournalier;
    private TypeAssurance type;
    private java.util.List<Reservation> reservations = new java.util.ArrayList<>();

    public Assurance() { }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getCoutJournalier() { return coutJournalier; }
    public void setCoutJournalier(double coutJournalier) { this.coutJournalier = coutJournalier; }

    public TypeAssurance getType() { return type; }
    public void setType(TypeAssurance type) { this.type = type; }

    public java.util.List<Reservation> getReservations() { return reservations; }
    public void setReservations(java.util.List<Reservation> reservations) { this.reservations = reservations; }

}
