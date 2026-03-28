package iot.model;

/**
 * Actionneur Volet Roulant
 * Permet de monter ou descendre un volet
 */
public class ActionneurVolet extends AppareilConnecte {
    
    private boolean estMonte = false;

    public ActionneurVolet(String nom) {
        super(nom);
    }

    @Override
    public String getType() { 
        return "ActionneurVolet"; 
    }

    @Override
    public String mesurer() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : actionneur non connecté");

        return "État du volet : " + (estMonte ? "MONTÉ ↑" : "DESCENDU ↓");
    }

    public String monter() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : actionneur non connecté");
        
        estMonte = true;
        return "Volet MONTÉ ↑";
    }

    public String descendre() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : actionneur non connecté");
        
        estMonte = false;
        return "Volet DESCENDU ↓";
    }

    public boolean isEstMonte() {
        return estMonte;
    }
}
