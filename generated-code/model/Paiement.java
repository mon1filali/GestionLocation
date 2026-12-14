package model;

import enumeration.*;
import java.time.LocalDate;

public class Paiement {
    private String numeroPaiement;
    private java.time.LocalDate datePaiement;
    private double montant;
    private ModePaiement modePaiement;
    private ContratLocation contratLocation;

    public Paiement() { }

    public String getNumeroPaiement() { return numeroPaiement; }
    public void setNumeroPaiement(String numeroPaiement) { this.numeroPaiement = numeroPaiement; }

    public java.time.LocalDate getDatePaiement() { return datePaiement; }
    public void setDatePaiement(java.time.LocalDate datePaiement) { this.datePaiement = datePaiement; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public ModePaiement getModePaiement() { return modePaiement; }
    public void setModePaiement(ModePaiement modePaiement) { this.modePaiement = modePaiement; }

    public ContratLocation getContratLocation() { return contratLocation; }
    public void setContratLocation(ContratLocation contratLocation) { this.contratLocation = contratLocation; }

    public Paiement creerPaiement(double montant, ModePaiement modePaiement) {
        return null;
    }

}
