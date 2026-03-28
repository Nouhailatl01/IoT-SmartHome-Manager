package iot.model;

/**
 * Capteur de Débit d'Eau
 * Mesure le débit d'eau (1-20 L/min)
 */
public class CapteurDebitEau extends AppareilConnecte {
    
    public CapteurDebitEau(String nom) {
        super(nom);
    }

    @Override
    public String getType() { 
        return "CapteurDebitEau"; 
    }

    @Override
    public String mesurer() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : capteur non connecté");

        int valeur = 1 + (int)(Math.random() * 20);
        return "Débit d'eau mesuré : " + valeur + " L/min";
    }
}
