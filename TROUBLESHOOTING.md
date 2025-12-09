# Résolution des problèmes de dépendances

## Erreur: "Could not resolve all files for configuration"

### Étapes de diagnostic:

1. **Vérifier les logs détaillés dans Android Studio:**
   - Ouvrez `Build` → `Build Output`
   - Regardez les messages d'erreur pour identifier quelle dépendance pose problème

2. **Tester la résolution manuellement:**
   ```bash
   ./gradlew :app:dependencies --configuration debugCompileClasspath
   ```

3. **Nettoyer le cache Gradle:**
   ```bash
   rm -rf ~/.gradle/caches
   rm -rf .gradle
   rm -rf app/build
   rm -rf build
   ```

4. **Si KSOAP2 est le problème, alternatives:**
   
   **Option A:** Utiliser la version JAR directement
   ```gradle
   implementation files('libs/ksoap2-android-assembly-3.6.4.jar')
   ```
   
   **Option B:** Télécharger depuis Maven Central manuellement
   - Allez sur: https://repo1.maven.org/maven2/com/google/code/ksoap2-android/ksoap2-android-assembly/3.6.4/
   - Téléchargez le JAR et placez-le dans `app/libs/`
   
   **Option C:** Utiliser une version alternative
   ```gradle
   implementation 'com.github.simplymadeapps:ksoap2-android:3.6.4'
   ```

5. **Vérifier la connectivité réseau:**
   - Assurez-vous que les repositories sont accessibles
   - Testez: https://repo.maven.apache.org/maven2/
   - Testez: https://maven.google.com/

### Solution rapide pour KSOAP2:

Si KSOAP2 ne peut pas être résolu, créez le dossier `app/libs/` et téléchargez le JAR:
```bash
mkdir -p app/libs
curl -o app/libs/ksoap2-android-assembly-3.6.4.jar \
  https://repo1.maven.org/maven2/com/google/code/ksoap2-android/ksoap2-android-assembly/3.6.4/ksoap2-android-assembly-3.6.4.jar
```

Puis dans `app/build.gradle`, remplacez:
```gradle
implementation 'com.google.code.ksoap2-android:ksoap2-android-assembly:3.6.4'
```

Par:
```gradle
implementation files('libs/ksoap2-android-assembly-3.6.4.jar')
```

