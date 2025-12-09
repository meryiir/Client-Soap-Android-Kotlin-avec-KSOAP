package com.example.Client.Soap.Android.Kotlin.avec.KSOAP.model;

public class Compte {
    private int id;
    private String code;
    private double solde;
    private TypeCompte typeCompte;

    public Compte() {
    }

    public Compte(int id, String code, double solde, TypeCompte typeCompte) {
        this.id = id;
        this.code = code;
        this.solde = solde;
        this.typeCompte = typeCompte;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public TypeCompte getTypeCompte() {
        return typeCompte;
    }

    public void setTypeCompte(TypeCompte typeCompte) {
        this.typeCompte = typeCompte;
    }
}


