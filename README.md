# Client SOAP Android Kotlin avec KSOAP

Application Android Kotlin qui utilise KSOAP2 pour consommer des services web SOAP.

## Structure du projet

Ce projet contient :
- **Service SOAP** : Un service Spring Boot SOAP qui s'exécute localement (port 8080)
- **Application Android** : Une application Android qui consomme le service SOAP

## Démarrage du service SOAP local

### Prérequis
- Java 17 ou supérieur
- Maven 3.6 ou supérieur

### Étapes pour démarrer le service

1. **Démarrer le service SOAP Spring Boot** :

```bash
# Depuis le répertoire racine du projet
./mvnw spring-boot:run
```

Ou sous Windows :
```bash
mvnw.cmd spring-boot:run
```

2. **Vérifier que le service est actif** :

Le service sera accessible à :
- WSDL : http://localhost:8080/ws/comptes.wsdl
- Endpoint SOAP : http://localhost:8080/ws

### Données de test

Le service contient 6 comptes de test :
- C001, C002, C003, C004 (comptes courants et épargne)
- P001, P002 (comptes professionnels)

## Configuration de l'application Android

### Pour émulateur Android

L'application est déjà configurée pour utiliser `10.0.2.2` (qui pointe vers localhost de la machine hôte) :

```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/ws"
```

### Pour appareil physique

Si vous testez sur un appareil physique, vous devez modifier l'URL dans `SoapService.kt` :

1. Trouvez l'adresse IP de votre machine :
   - Windows : `ipconfig`
   - Mac/Linux : `ifconfig` ou `ip addr`

2. Modifiez `SoapService.kt` :
```kotlin
private const val BASE_URL = "http://192.168.1.XXX:8080/ws" // Remplacez XXX par votre IP
```

3. Assurez-vous que l'appareil et la machine sont sur le même réseau Wi-Fi

## Permissions

L'application nécessite les permissions suivantes (déjà configurées dans `AndroidManifest.xml`) :
- `INTERNET` : Pour les appels réseau
- `ACCESS_NETWORK_STATE` : Pour vérifier la connectivité

## Structure du projet

- **Model** : Classes de données (`Compte`, `TypeCompte`)
- **Service** : Service SOAP (`SoapService.kt`)
- **Adapter** : Adapter RecyclerView (`CompteAdapter.kt`)
- **UI** : Layouts XML et MainActivity

## Fonctionnalités

- Chargement de tous les comptes depuis le service SOAP
- Recherche d'un compte par code
- Affichage des comptes dans un RecyclerView
- Gestion des erreurs et affichage des messages

## Dépendances principales

- KSOAP2 Android : Pour les appels SOAP
- Kotlin Coroutines : Pour les opérations asynchrones
- Material Design Components : Pour l'interface utilisateur
- RecyclerView : Pour l'affichage des listes

## Note importante

Assurez-vous que votre appareil/émulateur peut accéder à l'URL du service SOAP. Pour les tests locaux, utilisez `10.0.2.2` au lieu de `localhost` dans l'émulateur Android.

