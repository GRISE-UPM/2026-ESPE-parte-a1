package es.upm.grise.profundizacion.cruiseControl;

public class CruiseControl {

    private Speedometer speedometer;
    private Integer speedSet;
    private Integer speedLimit;

    /*
     * Constructor
     */
    public CruiseControl(Speedometer speedometer) {
        this.speedometer = speedometer;
        this.speedSet = null;
        this.speedLimit = null;
    }

    /*
     * Method to code / test
     */
    public void setSpeedSet(int speedSet) {

        if (speedSet <= 0) {
            throw new IncorrectSpeedSetException(
                "SpeedSet must be strictly greater than zero"
            );
        }

        if (speedLimit != null && speedSet > speedLimit) {
            throw new SpeedSetAboveSpeedLimitException(
                "SpeedSet cannot be greater than SpeedLimit"
            );
        }

        this.speedSet = speedSet;
    }

    /*
     * Other setters & getters
     */
    public Integer getSpeedLimit() {
        return speedLimit;
    }

    public void setSpeedLimit(Integer speedLimit) {
        this.speedLimit = speedLimit;
    }

    public Integer getSpeedSet() {
        return speedSet;
    }
}
