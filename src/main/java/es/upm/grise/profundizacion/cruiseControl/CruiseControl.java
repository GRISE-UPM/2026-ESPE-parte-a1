package es.upm.grise.profundizacion.cruiseControl;

public class CruiseControl {
	
	// Excepciones internas
	public static class IncorrectSpeedSetException extends Exception {
		public IncorrectSpeedSetException(String message) {
			super(message);
		}
	}
	
	public static class SpeedSetAboveSpeedLimitException extends Exception {
		public SpeedSetAboveSpeedLimitException(String message) {
			super(message);
		}
	}
	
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
	public void setSpeedSet(int speedSet) throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		// Validar que speedSet sea positivo
		if (speedSet <= 0) {
			throw new IncorrectSpeedSetException("Speed set must be greater than zero");
		}
		
		// Validar que speedSet no supere speedLimit si existe
		if (speedLimit != null && speedSet > speedLimit) {
			throw new SpeedSetAboveSpeedLimitException("Speed set cannot exceed speed limit");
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

	public void setSpeedSet(Integer speedSet) {
		
		this.speedSet = speedSet;
		
	}

	public void setpeedLimit(Integer speedLimit) {
		
		this.speedLimit = speedLimit;
		
	}	

}
