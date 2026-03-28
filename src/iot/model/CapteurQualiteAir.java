package iot.model;

/**
 * Capteur de Qualité de l'Air
 * Mesure la qualité de l'air (indice 0-100)
 */
public class CapteurQualiteAir extends AppareilConnecte {
    
    public CapteurQualiteAir(String nom) {
        super(nom);
    }

    @Override
    public String getType() { 
        return "CapteurQualiteAir"; 
    }

    @Override
    public String mesurer() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : capteur non connecté");

        int valeur = (int)(Math.random() * 101);
        String qualite = valeur > 80 ? "Mauvaise" : valeur > 60 ? "Moyenne" : 
                        valeur > 40 ? "Bonne" : "Excellente";
        return "Qualité de l'air : " + valeur + " (" + qualite + ")";
    }
}
