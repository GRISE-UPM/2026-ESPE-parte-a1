package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.CruiseControl.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.cruiseControl.CruiseControl.SpeedSetAboveSpeedLimitException;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;

class CruiseControlTest {
	
	private CruiseControl cruiseControl;
	private Speedometer speedometer;
	
	@BeforeEach
	public void setUp() {
		speedometer = new Speedometer();
		cruiseControl = new CruiseControl(speedometer);
	}
	
	
	@Test
    public void smokeTest() {
		assertNull(cruiseControl.getSpeedSet(), "speedSet debe iniciar en null");
		assertNull(cruiseControl.getSpeedLimit(), "speedLimit debe iniciar en null");
	}

	
	@Test
    public void setSpeedSetTest() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet(), "speedSet debe ser 100");
	}

	
	@Test
    public void setSpeedLimitTest() {
		cruiseControl.setSpeedLimit(120);
		assertEquals(120, cruiseControl.getSpeedLimit(), "speedLimit debe ser 120");
	}

	
	@Test
    public void setSpeedSetZeroThrowsExceptionTest() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(0);
		}, "Debe lanzar IncorrectSpeedSetException para speedSet = 0");
	}
	
	
	@Test
    public void setSpeedSetNegativeThrowsExceptionTest() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(-50);
		}, "Debe lanzar IncorrectSpeedSetException para speedSet negativo");
	}
	

	@Test
    public void setSpeedSetAboveSpeedLimitThrowsExceptionTest() {
		cruiseControl.setSpeedLimit(100);
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(150);
		}, "Debe lanzar SpeedSetAboveSpeedLimitException cuando speedSet > speedLimit");
	}  
	
}
