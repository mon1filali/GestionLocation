package model;

import enumeration.*;
import java.time.LocalDate;

public class VehiculeUtilitaire extends Vehicule {
    private double capaciteChargement;

    public VehiculeUtilitaire() { }

    public double getCapaciteChargement() { return capaciteChargement; }
    public void setCapaciteChargement(double capaciteChargement) { this.capaciteChargement = capaciteChargement; }

}
