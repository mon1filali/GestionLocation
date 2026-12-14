package model;

import enumeration.*;
import java.time.LocalDate;

public class Voiture extends Vehicule {
    private int nombrePlaces;
    private String typeCarburant;

    public Voiture() { }

    public int getNombrePlaces() { return nombrePlaces; }
    public void setNombrePlaces(int nombrePlaces) { this.nombrePlaces = nombrePlaces; }

    public String getTypeCarburant() { return typeCarburant; }
    public void setTypeCarburant(String typeCarburant) { this.typeCarburant = typeCarburant; }

}
