package iot.model;

/**
 * Exception levée lors d'une erreur lors de l'import/export de données
 */
public class ImportExportException extends AppareilException {
    public ImportExportException(String message) {
        super(message);
    }
}
