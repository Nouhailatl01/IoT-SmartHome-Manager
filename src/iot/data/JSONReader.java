package iot.data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import iot.model.*;
import java.io.FileReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JSONReader {
    public static List<AppareilConnecte> chargerDepuisJSON(String chemin) {
        List<AppareilConnecte> liste = new ArrayList<>();
        Gson gson = new Gson();
        
        // Convertir chemin relatif en chemin absolu si nécessaire
        String cheminAbsolu = chemin;
        if (!new java.io.File(chemin).isAbsolute() && !new java.io.File(chemin).exists()) {
            // Essayer depuis le répertoire du projet
            String projectDir = System.getProperty("user.dir");
            java.io.File testFile = new java.io.File(projectDir, chemin);
            if (testFile.exists()) {
                cheminAbsolu = testFile.getAbsolutePath();
            } else {
                // Essayer depuis Project/
                testFile = new java.io.File(projectDir + "/Project", chemin);
                if (testFile.exists()) {
                    cheminAbsolu = testFile.getAbsolutePath();
                }
            }
        }

        try (Reader reader = new FileReader(cheminAbsolu)) {
            // On lit le JSON comme une liste de Maps pour gérer les types dynamiquement
            Type listType = new TypeToken<List<Map<String, Object>>>(){}.getType();
            List<Map<String, Object>> data = gson.fromJson(reader, listType);

            for (Map<String, Object> obj : data) {
                String type = (String) obj.get("type");
                String nom = (String) obj.get("nom");
                boolean actif = (boolean) obj.get("actif");

                AppareilConnecte a = null;
                // Mapping vers vos classes modèles
                if ("CapteurTemperature".equals(type)) {
                    a = new CapteurTemperature(nom);
                } else if ("CapteurHumidite".equals(type)) {
                    a = new CapteurHumidite(nom);
                } else if ("CapteurQualiteAir".equals(type)) {
                    a = new CapteurQualiteAir(nom);
                } else if ("CapteurDebitEau".equals(type)) {
                    a = new CapteurDebitEau(nom);
                } else if ("ActionneurLumiere".equals(type)) {
                    a = new ActionneurLumiere(nom);
                } else if ("ActionneurVolet".equals(type)) {
                    a = new ActionneurVolet(nom);
                } else if ("ActionneurVentilation".equals(type)) {
                    a = new ActionneurVentilation(nom);
                } else if ("CameraIP".equals(type)) {
                    a = new CameraIP(nom);
                } else {
                    // Type inconnu - créer un CameraIP par défaut
                    a = new CameraIP(nom);
                }

                if (a != null) {
                    if (actif) a.connecter(); // Applique l'état initial
                    liste.add(a);
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur Gson : " + e.getMessage());
        }
        return liste;
    }
}