package iot.model;

import java.io.*;
import java.util.*;

/**
 * Classe de configuration globale du système IoT
 * Gère les paramètres de la maison intelligente
 */
public class ConfigMaison {
    private String nomMaison = "Maison Intelligente";
    private int seuilTemperature = 22;
    private int seuilHumidite = 60;
    private boolean modeEconomie = false;
    private int frequenceMesure = 5; // en secondes
    
    private static final String CONFIG_FILE = "config.properties";

    public ConfigMaison() {
        chargerConfiguration();
    }

    /**
     * Charge la configuration depuis le fichier properties
     */
    public void chargerConfiguration() {
        Properties props = new Properties();
        File file = new File(CONFIG_FILE);
        
        if (file.exists()) {
            try (FileInputStream fis = new FileInputStream(file)) {
                props.load(fis);
                nomMaison = props.getProperty("maison.nom", "Maison Intelligente");
                seuilTemperature = Integer.parseInt(props.getProperty("seuil.temperature", "22"));
                seuilHumidite = Integer.parseInt(props.getProperty("seuil.humidite", "60"));
                modeEconomie = Boolean.parseBoolean(props.getProperty("mode.economie", "false"));
                frequenceMesure = Integer.parseInt(props.getProperty("frequence.mesure", "5"));
            } catch (IOException e) {
                System.err.println("Erreur lors du chargement de la configuration : " + e.getMessage());
            }
        } else {
            sauvegarderConfiguration();
        }
    }

    /**
     * Sauvegarde la configuration dans le fichier properties
     */
    public void sauvegarderConfiguration() {
        Properties props = new Properties();
        props.setProperty("maison.nom", nomMaison);
        props.setProperty("seuil.temperature", String.valueOf(seuilTemperature));
        props.setProperty("seuil.humidite", String.valueOf(seuilHumidite));
        props.setProperty("mode.economie", String.valueOf(modeEconomie));
        props.setProperty("frequence.mesure", String.valueOf(frequenceMesure));

        try (FileOutputStream fos = new FileOutputStream(CONFIG_FILE)) {
            props.store(fos, "Configuration IoT Smart Home");
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde de la configuration : " + e.getMessage());
        }
    }

    // Getters et Setters
    public String getNomMaison() { return nomMaison; }
    public void setNomMaison(String nom) { this.nomMaison = nom; }

    public int getSeuilTemperature() { return seuilTemperature; }
    public void setSeuilTemperature(int seuil) { this.seuilTemperature = seuil; }

    public int getSeuilHumidite() { return seuilHumidite; }
    public void setSeuilHumidite(int seuil) { this.seuilHumidite = seuil; }

    public boolean isModeEconomie() { return modeEconomie; }
    public void setModeEconomie(boolean eco) { this.modeEconomie = eco; }

    public int getFrequenceMesure() { return frequenceMesure; }
    public void setFrequenceMesure(int freq) { this.frequenceMesure = freq; }
}
