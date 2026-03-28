package iot.model;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Classe de gestion de l'historique des mesures
 */
public class HistoriqueMesures {
    private Map<String, ArrayList<String>> historiques = new LinkedHashMap<>();
    private static final String HISTORIQUE_FILE = "historique.txt";
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public HistoriqueMesures() {
        chargerHistorique();
    }

    /**
     * Ajoute une mesure à l'historique
     */
    public void ajouterMesure(String appareilNom, String mesure) {
        String cle = appareilNom;
        String entree = dateFormat.format(new Date()) + " - " + mesure;
        
        historiques.computeIfAbsent(cle, k -> new ArrayList<>()).add(entree);
        sauvegarderHistorique();
    }

    /**
     * Récupère l'historique d'un appareil
     */
    public ArrayList<String> getHistorique(String appareilNom) {
        return historiques.getOrDefault(appareilNom, new ArrayList<>());
    }

    /**
     * Récupère tous les historiques
     */
    public Map<String, ArrayList<String>> getTousHistoriques() {
        return new LinkedHashMap<>(historiques);
    }

    /**
     * Efface l'historique d'un appareil
     */
    public void effacerHistorique(String appareilNom) {
        historiques.remove(appareilNom);
        sauvegarderHistorique();
    }

    /**
     * Efface tout l'historique
     */
    public void effacerToutHistorique() {
        historiques.clear();
        sauvegarderHistorique();
    }

    /**
     * Sauvegarde l'historique dans un fichier
     */
    public void sauvegarderHistorique() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(HISTORIQUE_FILE))) {
            for (Map.Entry<String, ArrayList<String>> entry : historiques.entrySet()) {
                writer.println("=== " + entry.getKey() + " ===");
                for (String mesure : entry.getValue()) {
                    writer.println(mesure);
                }
                writer.println();
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde de l'historique : " + e.getMessage());
        }
    }

    /**
     * Charge l'historique depuis le fichier
     */
    public void chargerHistorique() {
        File file = new File(HISTORIQUE_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            String appareilActuel = null;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("===") && line.endsWith("===")) {
                    appareilActuel = line.replace("=== ", "").replace(" ===", "");
                    historiques.putIfAbsent(appareilActuel, new ArrayList<>());
                } else if (!line.trim().isEmpty() && appareilActuel != null) {
                    historiques.get(appareilActuel).add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de l'historique : " + e.getMessage());
        }
    }
}
