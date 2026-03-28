package iot.model;

/**
 * Capteur d'Humidité
 * Mesure l'humidité relative de l'air (30-90%)
 */
public class CapteurHumidite extends AppareilConnecte {
    
    public CapteurHumidite(String nom) {
        super(nom);
    }

    @Override
    public String getType() { 
        return "CapteurHumidite"; 
    }

    @Override
    public String mesurer() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : capteur non connecté");

        int valeur = 30 + (int)(Math.random() * 61);
        return "Humidité mesurée : " + valeur + "%";
    }
}
