package es.upm.grise.profundizacion.cruiseControl;

public class Speedometer {
    private int currentSpeed;
    
    public Speedometer() {
        this.currentSpeed = 0;
    }
    
    public int getCurrentSpeed() {
        return this.currentSpeed;
    }
    
    public void setCurrentSpeed(int speed) {
        this.currentSpeed = speed;
    }
}
