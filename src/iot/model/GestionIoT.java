package iot.model;
import java.util.*;
import java.io.*;
import com.google.gson.*;

/**
 * Classe centrale de gestion IoT
 * Gère les appareils, l'historique et les logs
 */
public class GestionIoT {
    private final List<AppareilConnecte> appareils = new ArrayList<>();
    private final HistoriqueMesures historique = new HistoriqueMesures();
    private final LogsSysteme logs = new LogsSysteme();
    private final ConfigMaison config = new ConfigMaison();
    private static final String APPAREILS_FILE = "appareils_sauvegarde.json";

    public GestionIoT() {
        chargerAppareils();
    }

    public void ajouter(AppareilConnecte a) throws AppareilException {
        // Vérifier si le nom et le type existent déjà
        for (AppareilConnecte existant : appareils) {
            if (existant.getNom().equalsIgnoreCase(a.getNom()) && 
                existant.getType().equalsIgnoreCase(a.getType())) {
                throw new AppareilException("Erreur : Appareil déjà existant avec ce nom et type !");
            }
        }
        appareils.add(a);
        logs.logAction("Appareil '" + a.getNom() + "' (" + a.getType() + ") ajouté");
        sauvegarderAppareils();
    }

    public void supprimer(String nom, String type) throws AppareilException {
        AppareilConnecte a = rechercherParNomEtType(nom, type);
        appareils.remove(a);
        logs.logAction("Appareil '" + nom + "' (" + type + ") supprimé");
        sauvegarderAppareils();
    }

    public AppareilConnecte rechercherParNomEtType(String nom, String type) throws AppareilIntrouvableException {
        return appareils.stream()
                .filter(a -> a.getNom().equalsIgnoreCase(nom) && a.getType().equalsIgnoreCase(type))
                .findFirst()
                .orElseThrow(() -> new AppareilIntrouvableException("Impossible : appareil introuvable"));
    }

    public List<AppareilConnecte> getAppareils() {
        return Collections.unmodifiableList(appareils);
    }

    public HistoriqueMesures getHistorique() {
        return historique;
    }

    public LogsSysteme getLogs() {
        return logs;
    }

    public ConfigMaison getConfig() {
        return config;
    }

    /**
     * Sauvegarde les appareils en JSON
     */
    public void sauvegarderAppareils() {
        try {
            JsonArray jsonArray = new JsonArray();
            for (AppareilConnecte a : appareils) {
                JsonObject obj = new JsonObject();
                obj.addProperty("type", a.getClass().getSimpleName());
                obj.addProperty("nom", a.getNom());
                obj.addProperty("connecte", a.isConnecte());
                jsonArray.add(obj);
            }

            try (FileWriter writer = new FileWriter(APPAREILS_FILE)) {
                new GsonBuilder().setPrettyPrinting().create().toJson(jsonArray, writer);
            }
            logs.logImportExport("Appareils sauvegardés dans " + APPAREILS_FILE);
        } catch (IOException e) {
            logs.logErreur("Erreur sauvegarde appareils : " + e.getMessage());
        }
    }

    /**
     * Charge les appareils depuis JSON
     */
    public void chargerAppareils() {
        File file = new File(APPAREILS_FILE);
        if (!file.exists()) return;

        try (FileReader reader = new FileReader(file)) {
            JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();
            
            for (JsonElement element : jsonArray) {
                JsonObject obj = element.getAsJsonObject();
                String type = obj.get("type").getAsString();
                String nom = obj.get("nom").getAsString();
                boolean connecte = obj.get("connecte").getAsBoolean();

                AppareilConnecte appareil = creerAppareil(type, nom);
                if (appareil != null) {
                    if (connecte) {
                        try {
                            appareil.connecter();
                        } catch (AppareilException e) {
                            // Ignorer
                        }
                    }
                    appareils.add(appareil);
                }
            }
            logs.logImportExport("Appareils chargés depuis " + APPAREILS_FILE + " (" + appareils.size() + " appareils)");
        } catch (IOException e) {
            logs.logErreur("Erreur chargement appareils : " + e.getMessage());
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

    // ========== STATISTIQUES POUR LE DASHBOARD ==========

    /**
     * Compte les appareils connectés
     */
    public int getNombreAppareilsConnectes() {
        return (int) appareils.stream().filter(AppareilConnecte::isConnecte).count();
    }

    /**
     * Compte les appareils déconnectés
     */
    public int getNombreAppareilsDeconnectes() {
        return appareils.size() - getNombreAppareilsConnectes();
    }

    /**
     * Compte les capteurs
     */
    public int getNombreCapteurs() {
        return (int) appareils.stream()
                .filter(a -> a instanceof CapteurTemperature || a instanceof CapteurHumidite ||
                           a instanceof CapteurQualiteAir || a instanceof CapteurDebitEau)
                .count();
    }

    /**
     * Compte les actionneurs
     */
    public int getNombreActionneurs() {
        return (int) appareils.stream()
                .filter(a -> a instanceof ActionneurLumiere || a instanceof ActionneurVolet ||
                           a instanceof ActionneurVentilation)
                .count();
    }

    /**
     * Compte les caméras
     */
    public int getNombreCameras() {
        return (int) appareils.stream().filter(a -> a instanceof CameraIP).count();
    }

    /**
     * Nombre total de logs
     */
    public int getNombreLogs() {
        return logs.getLogs().size();
    }
}