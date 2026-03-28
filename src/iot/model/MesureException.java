package iot.model;

/**
 * Exception levée lors d'une erreur lors de la mesure
 */
public class MesureException extends AppareilException {
    public MesureException(String message) {
        super(message);
    }
}
