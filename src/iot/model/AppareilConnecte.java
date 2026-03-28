package iot.model;

public abstract class AppareilConnecte {
    private static int nextId = 1;
    private final int id;
    private final String nom;
    private boolean connecte;

    public AppareilConnecte(String nom) {
        this.id = nextId++;
        this.nom = nom;
        this.connecte = false;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public boolean isConnecte() { return connecte; }

    public void connecter() throws AppareilException {
        if (connecte) throw new AppareilDejaConnecteException("Actionneur déjà connecté");
        this.connecte = true;
    }

    public void deconnecter() throws AppareilException {
        if (!connecte) throw new AppareilNonConnecteException("Action interdite : capteur non connecté");
        this.connecte = false;
    }

    public abstract String getType();
    public abstract String mesurer() throws AppareilException;
}