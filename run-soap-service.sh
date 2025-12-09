#!/bin/bash

# Script pour démarrer le service SOAP local

echo "Démarrage du service SOAP Spring Boot..."
echo "Le service sera accessible à http://localhost:8080/ws/comptes.wsdl"
echo ""
echo "Pour arrêter le service, appuyez sur Ctrl+C"
echo ""

./mvnw spring-boot:run


