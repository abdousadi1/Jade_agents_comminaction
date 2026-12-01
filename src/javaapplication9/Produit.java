package javaapplication9;

import java.io.Serializable;

public class Produit implements Serializable {
    private String designation;
    private double prix;

    public Produit(String designation, double prix) {
        this.designation = designation;
        this.prix = prix;
    }
    public String getDesignation() { return designation; }
    public double getPrix() { return prix; }
    public String toString() { return designation + " - " + prix + " DA"; }
}