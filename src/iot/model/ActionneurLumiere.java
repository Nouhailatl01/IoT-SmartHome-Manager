package iot.model;

public class ActionneurLumiere extends AppareilConnecte {
    private boolean on = false;

    public ActionneurLumiere(String nom) {
        super(nom);
    }

    @Override
    public String getType() { return "ActionneurLumiere"; }

    @Override
    public String mesurer() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : capteur non connecté");

        on = !on;
        return on ? "Lumière activée" : "Lumière désactivée";
    }
}
