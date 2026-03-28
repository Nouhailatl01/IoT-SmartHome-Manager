package iot.controller;

import iot.model.*;
import iot.view.DashboardIoT;
import javax.swing.JOptionPane;
import iot.data.JSONReader;
import iot.data.ExcelReader;
import java.io.*;
import java.util.*;

/**
 * Contrôleur IoT - Gère la communication entre Model et View
 * Implémente le pattern MVC
 */
public class IoTController {
    private final GestionIoT model;
    private final DashboardIoT view;

    public IoTController(GestionIoT model, DashboardIoT view) {
        this.model = model;
        this.view = view;
        initEvents();
    }

    private void initEvents() {
        // Bouton Ajouter un appareil
        view.getBtnAjouter().addActionListener(e -> ajouterAppareil());

        // Bouton Supprimer un appareil
        view.getBtnSupprimer().addActionListener(e -> supprimerAppareil());

        // Actions sur les appareils
        view.getBtnConnecter().addActionListener(e -> executer("connecter"));
        view.getBtnDeconnecter().addActionListener(e -> executer("deconnecter"));
        view.getBtnMesurer().addActionListener(e -> executer("mesurer"));
        
        // Rafraîchissement et export
        view.getBtnRefresh().addActionListener(e -> view.updateUI());
        view.getBtnExporter().addActionListener(e -> exporterDonneesTxt());

        // Historique
        view.getCbSelectAppareil().addActionListener(e -> afficherHistoriqueAppareil());
        view.getBtnClearHistory().addActionListener(e -> effacerHistorique());

        // Logs
        view.getBtnRefreshLogs().addActionListener(e -> view.updateLogsDisplay());
        view.getBtnClearLogs().addActionListener(e -> effacerLogs());
    }

    /**
     * Ajoute un nouvel appareil
     */
    private void ajouterAppareil() {
        try {
            String nom = view.getTfNomAjout().getText().trim();
            if (nom.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Veuillez entrer un nom d'appareil", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String type = (String) view.getCbTypeAjout().getSelectedItem();
            AppareilConnecte a = creerAppareil(type, nom);

            if (a != null) {
                model.ajouter(a);
                view.getTfNomAjout().setText("");
                view.updateUI();
                view.updateNbAppareils();
                view.updateHistoriqueAppareilList();
                view.setStatus("Appareil '" + nom + "' ajouté !");
                view.logResult("✓ Appareil ajouté : " + nom + " (" + type + ")");
            }
        } catch (AppareilException ex) {
            view.logResult("✗ Erreur : " + ex.getMessage());
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            model.getLogs().logErreur("Ajout appareil échoué : " + ex.getMessage());
        }
    }

    /**
     * Supprime un appareil
     */
    private void supprimerAppareil() {
        try {
            String nom = view.getTfNomAjout().getText().trim();
            if (nom.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Veuillez entrer le nom d'un appareil", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String type = (String) view.getCbTypeAjout().getSelectedItem();
            model.supprimer(nom, type);
            view.getTfNomAjout().setText("");
            view.updateUI();
            view.updateNbAppareils();
            view.updateHistoriqueAppareilList();
            view.setStatus("Appareil supprimé !");
            view.logResult("✓ Appareil supprimé : " + nom);
        } catch (AppareilException ex) {
            view.logResult("✗ Erreur : " + ex.getMessage());
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Exécute une action sur un appareil (connecter, déconnecter, mesurer)
     */
    private void executer(String action) {
        try {
            String nom = view.getTfNomAction().getText().trim();
            String type = (String) view.getCbTypeAction().getSelectedItem();

            if (nom.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Veuillez entrer le nom d'un appareil", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            AppareilConnecte a = model.rechercherParNomEtType(nom, type);
            String res = "";

            switch (action) {
                case "connecter":
                    a.connecter();
                    res = "✓ Connecté";
                    model.getLogs().logConnexion(nom + " (" + type + ")");
                    break;
                case "deconnecter":
                    a.deconnecter();
                    res = "✓ Déconnecté";
                    model.getLogs().logDeconnexion(nom + " (" + type + ")");
                    break;
                case "mesurer":
                    res = "✓ " + a.mesurer();
                    model.getHistorique().ajouterMesure(nom, res);
                    break;
            }

            view.log(nom + " (" + type + ") : " + res);
            view.updateUI();
            view.updateLogsDisplay();
            view.setStatus(res);
        } catch (AppareilException ex) {
            view.log("✗ Erreur : " + ex.getMessage());
            model.getLogs().logErreur(ex.getMessage());
            view.updateLogsDisplay();
            view.setStatus("Erreur");
        }
    }

    /**
     * Exporte les appareils en fichier texte
     */
    private void exporterDonneesTxt() {
        try {
            File f = new File("export_appareils.txt");
            try (PrintWriter pw = new PrintWriter(new FileWriter(f))) {
                pw.println("╔════════════════════════════════════════════════════════╗");
                pw.println("║  LISTE DES APPAREILS IOT EXPORTÉE                       ║");
                pw.println("╚════════════════════════════════════════════════════════╝");
                pw.println("Exporté le : " + new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date()));
                pw.println("────────────────────────────────────────────────────────────");
                pw.println(String.format("%-15s | %-25s | %s", "Nom", "Type", "État"));
                pw.println("────────────────────────────────────────────────────────────");
                
                for (AppareilConnecte a : model.getAppareils()) {
                    String status = a.isConnecte() ? "CONNECTÉ" : "DÉCONNECTÉ";
                    pw.printf("%-15s | %-25s | %s\n", a.getNom(), a.getType(), status);
                }
                
                pw.println("────────────────────────────────────────────────────────────");
                pw.println("Total appareils : " + model.getAppareils().size());
            }

            model.getLogs().logImportExport("Export TXT effectué vers " + f.getAbsolutePath());
            view.updateLogsDisplay();
            JOptionPane.showMessageDialog(view, "✓ Fichier exporté : " + f.getAbsolutePath(), "Succès", JOptionPane.INFORMATION_MESSAGE);
            view.logResult("✓ Appareils exportés dans " + f.getName());
        } catch (IOException ex) {
            view.logResult("✗ Erreur export : " + ex.getMessage());
            model.getLogs().logErreur("Erreur export TXT : " + ex.getMessage());
            JOptionPane.showMessageDialog(view, "Erreur export : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Affiche l'historique d'un appareil sélectionné
     */
    private void afficherHistoriqueAppareil() {
        int selectedIndex = view.getCbSelectAppareil().getSelectedIndex();
        if (selectedIndex >= 0) {
            AppareilConnecte a = model.getAppareils().get(selectedIndex);
            view.displayHistorique(a.getNom());
        }
    }

    /**
     * Efface l'historique d'un appareil
     */
    private void effacerHistorique() {
        int selectedIndex = view.getCbSelectAppareil().getSelectedIndex();
        if (selectedIndex >= 0) {
            AppareilConnecte a = model.getAppareils().get(selectedIndex);
            model.getHistorique().effacerHistorique(a.getNom());
            view.displayHistorique(a.getNom());
            JOptionPane.showMessageDialog(view, "Historique effacé pour : " + a.getNom());
        }
    }

    /**
     * Efface tous les logs système
     */
    private void effacerLogs() {
        int confirm = JOptionPane.showConfirmDialog(view, "Êtes-vous sûr de vouloir effacer tous les logs ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            model.getLogs().effacerLogs();
            view.updateLogsDisplay();
            JOptionPane.showMessageDialog(view, "Tous les logs ont été effacés.");
        }
    }

    /**
     * Crée un appareil selon son type
     */
    private AppareilConnecte creerAppareil(String type, String nom) {
        switch (type) {
            case "CapteurTemperature":
                return new CapteurTemperature(nom);
            case "CapteurHumidite":
                return new CapteurHumidite(nom);
            case "CapteurQualiteAir":
                return new CapteurQualiteAir(nom);
            case "CapteurDebitEau":
                return new CapteurDebitEau(nom);
            case "ActionneurLumiere":
                return new ActionneurLumiere(nom);
            case "ActionneurVolet":
                return new ActionneurVolet(nom);
            case "ActionneurVentilation":
                return new ActionneurVentilation(nom);
            case "CameraIP":
                return new CameraIP(nom);
            default:
                return null;
        }
    }

    /**
     * Charge les données initiales
     */
    public void chargerDonneesInitiales() {
        try {
            String cheminJSON = "c:\\Users\\nouha\\Desktop\\rapport_java\\Project\\assets\\appareils.json";
            List<AppareilConnecte> extraits = JSONReader.chargerDepuisJSON(cheminJSON);
            if (extraits != null && !extraits.isEmpty()) {
                for (AppareilConnecte a : extraits) {
                    try {
                        model.ajouter(a);
                    } catch (Exception e) {
                        // Ignore les doublons
                    }
                }
            }
            view.updateUI();
            view.updateNbAppareils();
            view.updateHistoriqueAppareilList();
            model.getLogs().logImportExport("Données initiales chargées depuis appareils.json");
        } catch (Exception e) {
            model.getLogs().logErreur("Erreur chargement données initiales : " + e.getMessage());
        }
        view.updateLogsDisplay();
    }

    /**
     * Charge la configuration du système
     */
    public void chargerConfiguration() {
        view.afficherConfiguration();
        model.getLogs().logAction("Configuration système affichée");
        view.updateLogsDisplay();
    }
}