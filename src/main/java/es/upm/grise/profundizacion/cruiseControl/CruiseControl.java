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
	}
	
	
	
	/*
	 * Method to code / test
	 */
	public void setSpeedSet(int speedSet) {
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

	public void setSpeedSet(Integer speedSet) {
		
		this.speedSet = speedSet;
		
	}

	public void setpeedLimit(Integer speedLimit) {
		
		this.speedLimit = speedLimit;
		
	}	

}
