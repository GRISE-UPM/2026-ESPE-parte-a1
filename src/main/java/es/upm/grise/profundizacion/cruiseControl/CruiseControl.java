package es.upm.grise.profundizacion.cruiseControl;

public class CruiseControl {
	
	@SuppressWarnings("unused")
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
	
	
	

	public String setSpeedSet(int speedSet) {
		if (speedSet < 0) {
			throw new IllegalArgumentException("IncorrectSpeedSetException");
		}
		if (speedLimit != null && speedLimit < speedSet) {
			throw new IllegalArgumentException("SpeedSetAboveSpeedLimitException");
		}
		this.speedSet = speedSet;
		return String.valueOf(speedSet);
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
