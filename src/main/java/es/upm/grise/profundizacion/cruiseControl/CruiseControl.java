package es.upm.grise.profundizacion.cruiseControl;

import es.upm.grise.profundizacion.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.Response;
import es.upm.grise.profundizacion.SpeedSetAboveSpeedLimitException;

public class CruiseControl {
    
    private Integer speedSet;
    private Integer speedLimit;
    private boolean enabled;

    public CruiseControl() {
        this.speedSet = null;
        this.speedLimit = null;
        this.enabled = true;
    }

    public void setSpeedSet(int speedSet) 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        
        if (speedSet <= 0) {
            throw new IncorrectSpeedSetException(
                "La velocidad debe ser estrictamente mayor que cero");
        }
        
        if (this.speedLimit != null && speedSet > this.speedLimit) {
            throw new SpeedSetAboveSpeedLimitException(
                "La velocidad deseada no puede superar el limite establecido");
        }
        
        this.speedSet = speedSet;
    }

    public void setSpeedLimit(int speedLimit) {
        this.speedLimit = speedLimit;
    }

    public Response nextCommand(Speedometer speedometer) {
        if (!enabled) {
            return Response.DISABLED;
        }
        
        if (this.speedSet == null) {
            return Response.DISABLED;
        }
        
        int currentSpeed = speedometer.getCurrentSpeed();
        
        if (currentSpeed < this.speedSet) {
            return Response.ACCELERATE;
        } else if (currentSpeed > this.speedSet) {
            return Response.DECELERATE;
        } else {
            return Response.MAINTAIN;
        }
    }

    public void disable() {
        this.enabled = false;
        this.speedSet = null;
    }

    public Integer getSpeedSet() {
        return this.speedSet;
    }

    public Integer getSpeedLimit() {
        return this.speedLimit;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

}
