package es.upm.grise.profundizacion.cruiseControl;

public class CruiseControl {
    
    @SuppressWarnings("unused")
    private Speedometer speedometer;
    private Integer speedSet;
    private Integer speedLimit;
    
    public CruiseControl(Speedometer speedometer) {
        this.speedometer = speedometer;
        this.speedSet = null;
        this.speedLimit = null;
    }
    
    public void setSpeedSet(int speedSet) {
        if (speedSet <= 0) {
            throw new IncorrectSpeedSetException();
        }
        if (this.speedLimit != null && speedSet > this.speedLimit) {
            throw new SpeedSetAboveSpeedLimitException();
        }
        this.speedSet = speedSet;
    }
    
    public Integer getSpeedLimit() {
        return speedLimit;
    }
    
    public void setSpeedLimit(Integer speedLimit) {
        this.speedLimit = speedLimit;
    }
    
    public Integer getSpeedSet() {
        return speedSet;
    }
    
    public static class IncorrectSpeedSetException extends RuntimeException {
        public IncorrectSpeedSetException() {
            super("Speed set must be greater than zero");
        }
    }
    
    public static class SpeedSetAboveSpeedLimitException extends RuntimeException {
        public SpeedSetAboveSpeedLimitException() {
            super("Speed set cannot exceed speed limit");
        }
    }
}