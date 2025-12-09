# Instructions pour ajouter KSOAP2

## Problème
KSOAP2 n'est plus disponible sur Maven Central. Vous devez télécharger le JAR manuellement.

## Solution

### Étape 1 : Télécharger le JAR

1. Ouvrez votre navigateur
2. Allez sur : **https://github.com/simpligility/ksoap2-android/releases/tag/ksoap2-android-parent-3.6.4**
3. Téléchargez le fichier : **ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar**
4. Placez-le dans le dossier : **app/libs/**

### Étape 2 : Vérifier

Après avoir placé le fichier, vérifiez que :
- Le fichier existe : `app/libs/ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar`
- Le fichier fait plus de 1 MB (pas quelques bytes)

### Étape 3 : Synchroniser Gradle

Dans Android Studio :
1. Cliquez sur "Sync Project with Gradle Files" (icône éléphant)
2. Le projet devrait maintenant compiler sans erreur

## Alternative : Utiliser un fork JitPack

Si vous préférez utiliser un repository, vous pouvez essayer de modifier `app/build.gradle` :

```gradle
implementation 'com.github.simpligility:ksoap2-android:ksoap2-android-parent-3.6.4'
```

Mais cela peut ne pas fonctionner. La méthode manuelle est recommandée.

