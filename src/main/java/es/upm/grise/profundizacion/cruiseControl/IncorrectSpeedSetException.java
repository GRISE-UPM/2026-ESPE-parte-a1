package es.upm.grise.profundizacion.cruiseControl;

public class IncorrectSpeedSetException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public IncorrectSpeedSetException(String message) {
        super(message);
    }

}
