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
	
	
	

	public void setSpeedSet(int speedSet) {
		this.speedSet = speedSet;
		 if (speedSet < 0) {
      throw new IllegalArgumentException("IncorrectSpeedSetException");
    }
    if (speedLimit > speedSet) {
			this.speedSet = speedSet;
    }else{
	  throw new IllegalArgumentException("SpeedSetAboveSpeedLimitException");
    
		
	}

  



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
