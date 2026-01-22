package es.upm.grise.profundizacion.cruiseControl;

public class CruiseControl {
	
	private Speedometer speedometer;
	private Integer speedSet;
	private Integer speedLimit;

	public CruiseControl(Speedometer speedometer) {
		this.speedometer = speedometer;
	}

	public void setSpeedSet(int speedSet) {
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

	public String nextCommand(String command) {
		int currentSpeed = speedometer.getCurrentSpeed();
		
		if(command.equals("Acelerar")) {
			if(currentSpeed < speedSet) {
				return "Acelerar";
			}
		}
		
		if(command.equals("Frenar")) {
			if(currentSpeed > speedSet) {
				return "Frenar";
			}
		}
		
		return "Mantenga velocidad";
	}

	public void disable() {
		speedSet = null;
		speedLimit = null;
	}

}
