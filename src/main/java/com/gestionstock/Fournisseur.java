package com.gestionstock;
public class Fournisseur {

    private String nom;
    private String contact;
    public Fournisseur(String nom, String contact) {
        this.nom = nom;
        this.contact = contact;
        }
    public String getNom() {return nom;}
    public void setNom(String nom) { this.nom = nom;}
    public String getContact() {return contact;}
    public void setContact(String contact) { this.contact = contact;}
    @Override
    public String toString(){
        return "Fournisseur{nom='"+nom+"',contact='"+contact+"'}";
    }
}
