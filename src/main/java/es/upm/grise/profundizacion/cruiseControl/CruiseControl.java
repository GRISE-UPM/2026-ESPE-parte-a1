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
		speedSet = null;
		speedLimit = null;
		this.speedometer = speedometer;
	}
	
	
	
	/*
	 * Method to code / test
	 */
	public void setSpeedSet(int speedSet) {
		if(speedSet <= 0){
			IncorrectSpeedSetException();
		}

		if(this.speedLimit < speedSet){
			SpeedSetAboveSpeedLimitException();
		}

		this.speedSet = speedSet;
	}
	
	

	private void SpeedSetAboveSpeedLimitException() {
		throw new UnsupportedOperationException("La velocidad a mantener no puede superar el limite ya establecido");
	}



	private void IncorrectSpeedSetException() {
		throw new UnsupportedOperationException("El valor de la velocidad a mantener no debe ser menor o igual que cero");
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
