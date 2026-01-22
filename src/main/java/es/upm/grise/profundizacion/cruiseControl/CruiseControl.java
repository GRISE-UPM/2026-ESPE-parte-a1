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
		if (speedSet <= 0) {
			throw new RuntimeException("La velocidad establecida debe ser mayor que 0");
		}
		if (speedLimit != null && speedSet > speedLimit) {
			throw new RuntimeException("La velocidiad establecida no debe ser mayor al limite de velocidad");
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

}
