#!/bin/bash

# Script pour télécharger KSOAP2 depuis GitHub

echo "Téléchargement de KSOAP2..."

LIB_DIR="app/libs"
mkdir -p "$LIB_DIR"

# URL directe vers le fichier JAR sur GitHub
JAR_URL="https://github.com/simpligility/ksoap2-android/releases/download/ksoap2-android-parent-3.6.4/ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar"
JAR_FILE="$LIB_DIR/ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar"

echo "Tentative de téléchargement depuis GitHub..."
curl -L "$JAR_URL" -o "$JAR_FILE"

if [ -f "$JAR_FILE" ] && [ -s "$JAR_FILE" ]; then
    FILE_TYPE=$(file "$JAR_FILE" | grep -i "jar\|zip\|java")
    if [ -z "$FILE_TYPE" ]; then
        echo "Erreur: Le fichier téléchargé n'est pas un JAR valide"
        echo "Veuillez télécharger manuellement depuis:"
        echo "https://github.com/simpligility/ksoap2-android/releases/tag/ksoap2-android-parent-3.6.4"
        rm -f "$JAR_FILE"
        exit 1
    else
        echo "✓ KSOAP2 téléchargé avec succès: $JAR_FILE"
        exit 0
    fi
else
    echo "Erreur: Le téléchargement a échoué"
    echo "Veuillez télécharger manuellement le fichier:"
    echo "ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar"
    echo "depuis: https://github.com/simpligility/ksoap2-android/releases/tag/ksoap2-android-parent-3.6.4"
    echo "et placez-le dans: $LIB_DIR/"
    exit 1
fi

