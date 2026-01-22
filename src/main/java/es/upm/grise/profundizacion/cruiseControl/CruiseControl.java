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
	}

	/*
	 * Method to code / test
	 */
	public void setSpeedSet(int speedSet) {
		if (speedSet <= 0) {
			throw Exception("IncorrectSpeedSEtException");
		}
		if (getSpeedLimit()) {
			speedSet = getSpeedSet();
			throw Exception("SpeedSetAboveSpeedLimitException");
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
