package com.example.Client.Soap.Android.Kotlin.avec.KSOAP.model;

public class TypeCompte {
    private int id;
    private String code;
    private String libelle;

    public TypeCompte() {
    }

    public TypeCompte(int id, String code, String libelle) {
        this.id = id;
        this.code = code;
        this.libelle = libelle;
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

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}


