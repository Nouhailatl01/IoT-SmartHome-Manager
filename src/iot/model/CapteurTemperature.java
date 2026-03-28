package iot.model;

public class CapteurTemperature extends AppareilConnecte {
    public CapteurTemperature(String nom) {
        super(nom);
    }

    @Override
    public String getType() { return "CapteurTemperature"; }

    @Override
    public String mesurer() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : capteur non connecté");

        int valeur = 15 + (int)(Math.random() * 16);
        return "Température mesurée : " + valeur + "°C";
    }
}
