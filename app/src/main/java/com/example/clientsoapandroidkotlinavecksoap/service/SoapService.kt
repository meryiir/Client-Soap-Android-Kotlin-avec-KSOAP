package com.example.clientsoapandroidkotlinavecksoap.service

import com.example.clientsoapandroidkotlinavecksoap.model.Compte
import com.example.clientsoapandroidkotlinavecksoap.model.TypeCompte
import java.util.Date

// KSOAP2 imports - Décommentez ces lignes après avoir ajouté le JAR KSOAP2 dans app/libs/
// import org.ksoap2.SoapEnvelope
// import org.ksoap2.serialization.PropertyInfo
// import org.ksoap2.serialization.SoapObject
// import org.ksoap2.serialization.SoapSerializationEnvelope
// import org.ksoap2.transport.HttpTransportSE

class SoapService {
    companion object {
        // Configuration pour le service SOAP local
        private const val NAMESPACE = "http://example.com/soap/"
        // Pour émulateur Android: 10.0.2.2 pointe vers localhost de la machine hôte
        // Pour appareil physique: utilisez l'IP de votre machine (ex: 192.168.1.100)
        private const val BASE_URL = "http://10.0.2.2:8080/ws"
        private const val SOAP_ACTION = "$NAMESPACE"
    }

    /**
     * Récupère la liste des comptes depuis le service SOAP
     * 
     * NOTE: Version temporaire avec données de test.
     * Après avoir ajouté le JAR KSOAP2 dans app/libs/, décommentez le code SOAP ci-dessous.
     */
    suspend fun getComptes(): List<Compte> {
        // TODO: TÉLÉCHARGER KSOAP2 depuis https://github.com/simpligility/ksoap2-android/releases/tag/ksoap2-android-parent-3.6.4
        // Placez ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar dans app/libs/
        // Puis décommentez le code SOAP ci-dessous
        
        // VERSION TEMPORAIRE: Retourne des données de test pour permettre la compilation
        return getTestComptes()
        
        /* DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2:
        return try {
            val methodName = "getListeComptesRequest"
            val soapRequest = SoapObject(NAMESPACE, methodName)
            
            // Configuration de l'enveloppe SOAP
            val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11)
            envelope.setOutputSoapObject(soapRequest)
            envelope.dotNet = false
            
            // Transport HTTP - utiliser l'endpoint SOAP
            val httpTransport = HttpTransportSE(BASE_URL)
            httpTransport.call("$SOAP_ACTION$methodName", envelope)
            
            // Récupération de la réponse
            val response = envelope.response as SoapObject
            parseComptesFromSoap(response)
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
        */
    }
    
    // Stockage temporaire en mémoire (sera remplacé par les appels SOAP)
    private val comptesStorage = mutableListOf<Compte>()
    
    init {
        // Initialiser avec des données de test
        val typeCourant = TypeCompte(1, "COURANT", "Compte Courant")
        val typeEpargne = TypeCompte(2, "EPARGNE", "Compte Épargne")
        val dateCreation = Date() // Date actuelle
        
        comptesStorage.addAll(listOf(
            Compte(1, "C001", 2000.0, typeCourant, dateCreation),
            Compte(2, "C002", 30007.0, typeCourant, dateCreation),
            Compte(3, "C003", 45999.688, typeEpargne, dateCreation)
        ))
    }
    
    /**
     * Données de test temporaires
     */
    private fun getTestComptes(): List<Compte> {
        return comptesStorage.toList()
    }
    
    /**
     * Crée un nouveau compte
     */
    suspend fun createCompte(solde: Double, typeCompte: TypeCompte): Compte {
        // TODO: Implémenter l'appel SOAP pour créer un compte
        val newId = (comptesStorage.maxOfOrNull { it.id } ?: 0) + 1
        val newCode = "C${String.format("%03d", newId)}"
        val newCompte = Compte(newId, newCode, solde, typeCompte)
        comptesStorage.add(newCompte)
        return newCompte
    }
    
    /**
     * Met à jour un compte existant
     */
    suspend fun updateCompte(compte: Compte): Boolean {
        // TODO: Implémenter l'appel SOAP pour mettre à jour un compte
        val index = comptesStorage.indexOfFirst { it.id == compte.id }
        return if (index >= 0) {
            comptesStorage[index] = compte
            true
        } else {
            false
        }
    }
    
    /**
     * Supprime un compte
     */
    suspend fun deleteCompte(compteId: Int): Boolean {
        // TODO: Implémenter l'appel SOAP pour supprimer un compte
        return comptesStorage.removeIf { it.id == compteId }
    }

    /**
     * Récupère un compte par son code
     * 
     * NOTE: Version temporaire avec données de test.
     * Après avoir ajouté le JAR KSOAP2 dans app/libs/, décommentez le code SOAP ci-dessous.
     */
    suspend fun getCompteByCode(code: String): Compte? {
        // TODO: TÉLÉCHARGER KSOAP2 depuis https://github.com/simpligility/ksoap2-android/releases/tag/ksoap2-android-parent-3.6.4
        // Placez ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar dans app/libs/
        // Puis décommentez le code SOAP ci-dessous
        
        // VERSION TEMPORAIRE: Retourne des données de test pour permettre la compilation
        return getTestComptes().find { it.code == code }
        
        /* DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2:
        return try {
            val methodName = "getCompteByCodeRequest"
            val soapRequest = SoapObject(NAMESPACE, methodName)
            
            // Ajout du paramètre code
            val propCode = PropertyInfo()
            propCode.name = "code"
            propCode.value = code
            propCode.type = String::class.java
            soapRequest.addProperty(propCode)
            
            // Configuration de l'enveloppe SOAP
            val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11)
            envelope.setOutputSoapObject(soapRequest)
            envelope.dotNet = false
            
            // Transport HTTP - utiliser l'endpoint SOAP
            val httpTransport = HttpTransportSE(BASE_URL)
            httpTransport.call("$SOAP_ACTION$methodName", envelope)
            
            // Récupération de la réponse
            val response = envelope.response as SoapObject
            parseCompteFromSoapResponse(response)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
        */
    }

    /**
     * Parse une liste de comptes depuis un objet SOAP
     * DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2
     */
    /* DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2:
    private fun parseComptesFromSoap(soapObject: SoapObject): List<Compte> {
        val comptes = mutableListOf<Compte>()
        
        try {
            // Spring WS retourne getListeComptesResponse avec une propriété "comptes"
            val comptesProperty = soapObject.getProperty("comptes")
            
            if (comptesProperty is SoapObject) {
                // Si c'est un seul compte
                val compte = parseCompteFromSoap(comptesProperty)
                compte?.let { comptes.add(it) }
            } else if (comptesProperty is org.ksoap2.serialization.SoapPrimitive) {
                // Si c'est une liste comme primitive, essayer de parser différemment
                val itemCount = soapObject.propertyCount
                for (i in 0 until itemCount) {
                    val item = soapObject.getProperty(i) as? SoapObject
                    item?.let {
                        if (it.name == "comptes" || it.name == "compte") {
                            val compte = parseCompteFromSoap(it)
                            compte?.let { comptes.add(it) }
                        }
                    }
                }
            } else {
                // Essayer de parser directement les propriétés
                val itemCount = soapObject.propertyCount
                for (i in 0 until itemCount) {
                    val prop = soapObject.getProperty(i)
                    if (prop is SoapObject) {
                        val compte = parseCompteFromSoap(prop)
                        compte?.let { comptes.add(it) }
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            // Fallback: essayer de parser toutes les propriétés
            try {
                val itemCount = soapObject.propertyCount
                for (i in 0 until itemCount) {
                    val prop = soapObject.getProperty(i)
                    if (prop is SoapObject && prop.name == "compte") {
                        val compte = parseCompteFromSoap(prop)
                        compte?.let { comptes.add(it) }
                    } else if (prop is java.util.Vector<*>) {
                        @Suppress("UNCHECKED_CAST")
                        val vector = prop as? java.util.Vector<SoapObject>
                        vector?.forEach { item ->
                            val compte = parseCompteFromSoap(item)
                            compte?.let { comptes.add(it) }
                        }
                    }
                }
            } catch (e2: Exception) {
                e2.printStackTrace()
            }
        }
        
        return comptes
    }
    */
    
    /**
     * Parse la réponse getCompteByCodeResponse
     * DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2
     */
    /* DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2:
    private fun parseCompteFromSoapResponse(soapObject: SoapObject): Compte? {
        return try {
            // Spring WS retourne getCompteByCodeResponse avec une propriété "compte"
            val compteProperty = soapObject.getProperty("compte")
            if (compteProperty is SoapObject) {
                parseCompteFromSoap(compteProperty)
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
    */

    /**
     * Parse un compte depuis un objet SOAP
     * DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2
     */
    /* DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2:
    private fun parseCompteFromSoap(soapObject: SoapObject): Compte? {
        return try {
            val id = getPropertyAsInt(soapObject, "id")
            val code = getPropertyAsString(soapObject, "code") ?: ""
            val solde = getPropertyAsDouble(soapObject, "solde")
            
            // Parse TypeCompte
            val typeCompteObj = soapObject.getProperty("typeCompte") as? SoapObject
            val typeCompte = if (typeCompteObj != null) {
                val typeId = getPropertyAsInt(typeCompteObj, "id")
                val typeCode = getPropertyAsString(typeCompteObj, "code") ?: ""
                val typeLibelle = getPropertyAsString(typeCompteObj, "libelle") ?: ""
                TypeCompte(typeId, typeCode, typeLibelle)
            } else {
                TypeCompte(0, "", "")
            }
            
            Compte(id, code, solde, typeCompte)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
    */

    /* DÉCOMMENTEZ APRÈS AVOIR AJOUTÉ KSOAP2:
    private fun getPropertyAsString(soapObject: SoapObject, propertyName: String): String? {
        return try {
            val property = soapObject.getProperty(propertyName)
            property?.toString()
        } catch (e: Exception) {
            null
        }
    }

    private fun getPropertyAsInt(soapObject: SoapObject, propertyName: String): Int {
        return try {
            val property = soapObject.getProperty(propertyName)
            when (property) {
                is Int -> property
                is String -> property.toIntOrNull() ?: 0
                else -> 0
            }
        } catch (e: Exception) {
            0
        }
    }

    private fun getPropertyAsDouble(soapObject: SoapObject, propertyName: String): Double {
        return try {
            val property = soapObject.getProperty(propertyName)
            when (property) {
                is Double -> property
                is Float -> property.toDouble()
                is String -> property.toDoubleOrNull() ?: 0.0
                else -> 0.0
            }
        } catch (e: Exception) {
            0.0
        }
    }
    */
}

