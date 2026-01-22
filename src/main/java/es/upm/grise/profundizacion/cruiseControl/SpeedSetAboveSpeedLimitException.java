package es.upm.grise.profundizacion.cruiseControl;

public class SpeedSetAboveSpeedLimitException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public SpeedSetAboveSpeedLimitException(String message) {
        super(message);
    }

}
