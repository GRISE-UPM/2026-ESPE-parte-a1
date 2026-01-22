package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.cruiseControl.SpeedSetAboveSpeedLimitException;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;

class CruiseControlTest {

	@Test
	void setSpeedSetAcceptsPositiveValue() {
		CruiseControl cruiseControl = new CruiseControl(new Speedometer());

		cruiseControl.setSpeedSet(50);

		assertEquals(50, cruiseControl.getSpeedSet());
	}

	@Test
	void setSpeedSetRejectsZeroOrNegative() {
		CruiseControl cruiseControl = new CruiseControl(new Speedometer());

		assertThrows(IncorrectSpeedSetException.class, () -> cruiseControl.setSpeedSet(0));
		assertThrows(IncorrectSpeedSetException.class, () -> cruiseControl.setSpeedSet(-10));
	}

	@Test
	void setSpeedSetRejectsAboveSpeedLimit() {
		CruiseControl cruiseControl = new CruiseControl(new Speedometer());
		cruiseControl.setSpeedLimit(80);

		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> cruiseControl.setSpeedSet(90));
	}
}
