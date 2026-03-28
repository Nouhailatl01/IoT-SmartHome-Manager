package iot.data;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ExcelReader {
    public static Map<String, String> chargerConfig(String chemin) {
        Map<String, String> config = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(chemin))) {
            String ligne;
            // Lire chaque ligne du fichier CSV
            while ((ligne = br.readLine()) != null) {
                String[] colonnes = ligne.split(",");
                if (colonnes.length >= 2) {
                    // Associer la Clé à sa Valeur (ex: Maison -> Villa ENSAO 01)
                    config.put(colonnes[0].trim(), colonnes[1].trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur de lecture CSV : " + e.getMessage());
        }
        return config;
    }
}