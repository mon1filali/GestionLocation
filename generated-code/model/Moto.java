package model;

import enumeration.*;
import java.time.LocalDate;

public class Moto extends Vehicule {
    private int cylindree;

    public Moto() { }

    public int getCylindree() { return cylindree; }
    public void setCylindree(int cylindree) { this.cylindree = cylindree; }

}
