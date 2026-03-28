package iot.model;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Classe de gestion des logs système
 * Enregistre les actions, erreurs, connexions, etc.
 */
public class LogsSysteme {
    private ArrayList<String> logs = new ArrayList<>();
    private static final String LOG_FILE = "logs_systeme.txt";
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public LogsSysteme() {
        chargerLogs();
    }

    /**
     * Ajoute un log au système
     */
    public void ajouterLog(String type, String message) {
        String timestamp = dateFormat.format(new Date());
        String entree = String.format("[%s] <%s> %s", timestamp, type.toUpperCase(), message);
        logs.add(entree);
        sauvegarderLogs();
    }

    /**
     * Ajoute un log de connexion
     */
    public void logConnexion(String appareilNom) {
        ajouterLog("CONNEXION", "Appareil '" + appareilNom + "' connecté");
    }

    /**
     * Ajoute un log de déconnexion
     */
    public void logDeconnexion(String appareilNom) {
        ajouterLog("DECONNEXION", "Appareil '" + appareilNom + "' déconnecté");
    }

    /**
     * Ajoute un log d'erreur
     */
    public void logErreur(String message) {
        ajouterLog("ERREUR", message);
    }

    /**
     * Ajoute un log d'action utilisateur
     */
    public void logAction(String action) {
        ajouterLog("ACTION", action);
    }

    /**
     * Ajoute un log d'import/export
     */
    public void logImportExport(String operation) {
        ajouterLog("IMPORT/EXPORT", operation);
    }

    /**
     * Récupère tous les logs
     */
    public ArrayList<String> getTousLogs() {
        return new ArrayList<>(logs);
    }

    /**
     * Récupère les N derniers logs
     */
    public ArrayList<String> getDernierLogs(int nombre) {
        int start = Math.max(0, logs.size() - nombre);
        return new ArrayList<>(logs.subList(start, logs.size()));
    }

    /**
     * Efface tous les logs
     */
    public void effacerLogs() {
        logs.clear();
        sauvegarderLogs();
    }

    /**
     * Sauvegarde les logs dans un fichier
     */
    public void sauvegarderLogs() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE))) {
            for (String log : logs) {
                writer.println(log);
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde des logs : " + e.getMessage());
        }
    }

    /**
     * Charge les logs depuis le fichier
     */
    public void chargerLogs() {
        File file = new File(LOG_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    logs.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement des logs : " + e.getMessage());
        }
    }

    /**
     * Retourne la liste des logs
     */
    public ArrayList<String> getLogs() {
        return logs;
    }
}
