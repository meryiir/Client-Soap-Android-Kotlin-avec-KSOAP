package com.example.Client.Soap.Android.Kotlin.avec.KSOAP.service;

import com.example.Client.Soap.Android.Kotlin.avec.KSOAP.model.Compte;
import com.example.Client.Soap.Android.Kotlin.avec.KSOAP.model.TypeCompte;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CompteService {
    
    private List<Compte> comptes = new ArrayList<>();
    
    @PostConstruct
    public void init() {
        // Données de test
        TypeCompte typeCourant = new TypeCompte(1, "COURANT", "Compte Courant");
        TypeCompte typeEpargne = new TypeCompte(2, "EPARGNE", "Compte Épargne");
        TypeCompte typeProfessionnel = new TypeCompte(3, "PRO", "Compte Professionnel");
        
        comptes.add(new Compte(1, "C001", 1500.50, typeCourant));
        comptes.add(new Compte(2, "C002", 5000.75, typeEpargne));
        comptes.add(new Compte(3, "C003", 850.25, typeCourant));
        comptes.add(new Compte(4, "C004", 12000.00, typeEpargne));
        comptes.add(new Compte(5, "P001", 3500.00, typeProfessionnel));
        comptes.add(new Compte(6, "P002", 9750.50, typeProfessionnel));
    }
    
    public List<Compte> getAllComptes() {
        return comptes;
    }
    
    public Compte getCompteByCode(String code) {
        Optional<Compte> compte = comptes.stream()
                .filter(c -> c.getCode().equals(code))
                .findFirst();
        return compte.orElse(null);
    }
}


