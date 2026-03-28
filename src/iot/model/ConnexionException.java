package iot.model;

/**
 * Exception levée lors d'une erreur de connexion/déconnexion d'appareil
 */
public class ConnexionException extends AppareilException {
    public ConnexionException(String message) {
        super(message);
    }
}
