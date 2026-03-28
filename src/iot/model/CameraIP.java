package iot.model;

public class CameraIP extends AppareilConnecte {
    public CameraIP(String nom) {
        super(nom);
    }

    @Override
    public String getType() { return "CameraIP"; }

    @Override
    public String mesurer() throws AppareilException {
        if (!isConnecte())
            throw new AppareilNonConnecteException("Action interdite : capteur non connecté");

        return "Image capturée";
    }
}
