package model;

import enumeration.*;
import java.time.LocalDate;

public class Categorie {
    private String code;
    private String nom;
    private String description;
    private double tarifJournalier;
    private java.util.List<Vehicule> vehicules = new java.util.ArrayList<>();

    public Categorie() { }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getTarifJournalier() { return tarifJournalier; }
    public void setTarifJournalier(double tarifJournalier) { this.tarifJournalier = tarifJournalier; }

    public java.util.List<Vehicule> getVehicules() { return vehicules; }
    public void setVehicules(java.util.List<Vehicule> vehicules) { this.vehicules = vehicules; }

}
