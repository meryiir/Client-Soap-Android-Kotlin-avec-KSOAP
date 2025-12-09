# Instructions pour télécharger KSOAP2

KSOAP2 n'est plus disponible sur Maven Central. Voici comment l'obtenir :

## Option 1 : Téléchargement manuel depuis GitHub

1. Allez sur : https://github.com/simpligility/ksoap2-android/releases/tag/ksoap2-android-parent-3.6.4

2. Téléchargez le fichier : `ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar`

3. Placez-le dans le dossier `app/libs/` de votre projet

4. Dans `app/build.gradle`, remplacez :
   ```gradle
   implementation 'com.github.simplymadeapps:ksoap2-android:3.6.4'
   ```
   
   Par :
   ```gradle
   implementation files('libs/ksoap2-android-assembly-3.6.4-jar-with-dependencies.jar')
   ```

## Option 2 : Utiliser le fork JitPack (recommandé)

Le projet est déjà configuré pour utiliser JitPack. Si cela ne fonctionne pas, essayez :

```gradle
implementation 'com.github.simplymadeapps:ksoap2-android:3.6.4'
```

## Option 3 : Cloner et compiler depuis GitHub

```bash
git clone https://github.com/simpligility/ksoap2-android.git
cd ksoap2-android
mvn clean install
# Le JAR sera dans le dossier target/
```

Copiez ensuite le JAR vers `app/libs/`

