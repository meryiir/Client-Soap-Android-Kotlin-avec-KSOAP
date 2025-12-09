package com.example.Client.Soap.Android.Kotlin.avec.KSOAP.endpoint;

import com.example.Client.Soap.Android.Kotlin.avec.KSOAP.model.Compte;
import com.example.Client.Soap.Android.Kotlin.avec.KSOAP.service.CompteService;
import com.example.Client.Soap.Android.Kotlin.avec.KSOAP.soap.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class CompteEndpoint {
    
    private static final String NAMESPACE_URI = "http://example.com/soap/";
    
    private CompteService compteService;
    
    @Autowired
    public CompteEndpoint(CompteService compteService) {
        this.compteService = compteService;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getListeComptesRequest")
    @ResponsePayload
    public GetListeComptesResponse getListeComptes(@RequestPayload GetListeComptesRequest request) {
        GetListeComptesResponse response = new GetListeComptesResponse();
        response.setComptes(compteService.getAllComptes());
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getCompteByCodeRequest")
    @ResponsePayload
    public GetCompteByCodeResponse getCompteByCode(@RequestPayload GetCompteByCodeRequest request) {
        GetCompteByCodeResponse response = new GetCompteByCodeResponse();
        Compte compte = compteService.getCompteByCode(request.getCode());
        response.setCompte(compte);
        return response;
    }
}


