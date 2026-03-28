package iot.model;

/**
 * Actionneur Ventilation
 * Contrôle la ventilation sur 3 niveaux : 0 (OFF), 1, 2, 3
 */
public class ActionneurVentilation extends AppareilConnecte {
    
    private int niveau = 0; // 0 = OFF, 1 = Bas, 2 = Moyen, 3 = Haut

    public ActionneurVentilation(String nom) {
        super(nom);
    }

    @Override
    public String getType() { 
        return "ActionneurVentilation"; 
    }

    @Override
    public String mesurer() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : actionneur non connecté");

        String niveauStr = niveau == 0 ? "OFF" : "Niveau " + niveau;
        return "Ventilation : " + niveauStr;
    }

    public String setNiveau(int n) throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : actionneur non connecté");
        
        if (n < 0 || n > 3)
            throw new AppareilException("Niveau invalide : doit être entre 0 et 3");
        
        this.niveau = n;
        String niveauStr = n == 0 ? "OFF" : "Niveau " + n;
        return "Ventilation réglée à : " + niveauStr;
    }

    public int getNiveau() {
        return niveau;
    }
}
