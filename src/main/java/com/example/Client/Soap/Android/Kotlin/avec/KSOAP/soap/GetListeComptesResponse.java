package com.example.Client.Soap.Android.Kotlin.avec.KSOAP.soap;

import com.example.Client.Soap.Android.Kotlin.avec.KSOAP.model.Compte;
import java.util.List;

public class GetListeComptesResponse {
    private List<Compte> comptes;

    public List<Compte> getComptes() {
        return comptes;
    }

    public void setComptes(List<Compte> comptes) {
        this.comptes = comptes;
    }
}


