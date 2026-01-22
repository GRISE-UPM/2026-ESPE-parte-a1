package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;

class CruiseControlTest {
	
	@Test
	public void testSetSpeedSet() {
		Speedometer speedometer = new Speedometer();
		CruiseControl cruiseControl = new CruiseControl(speedometer);
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedLimit() {
		Speedometer speedometer = new Speedometer();
		CruiseControl cruiseControl = new CruiseControl(speedometer);
		cruiseControl.setSpeedLimit(120);
		assertEquals(120, cruiseControl.getSpeedLimit());
	}
	
	@Test
	public void testNextCommandAcelerar() {
		Speedometer speedometer = new Speedometer();
		CruiseControl cruiseControl = new CruiseControl(speedometer);
		cruiseControl.setSpeedSet(100);
		speedometer.setCurrentSpeed(80);
		String result = cruiseControl.nextCommand("Acelerar");
		assertEquals("Acelerar", result);
	}
	
	@Test
	public void testNextCommandFrenar() {
		Speedometer speedometer = new Speedometer();
		CruiseControl cruiseControl = new CruiseControl(speedometer);
		cruiseControl.setSpeedSet(100);
		speedometer.setCurrentSpeed(120);
		String result = cruiseControl.nextCommand("Frenar");
		assertEquals("Frenar", result);
	}
	
	@Test
	public void testNextCommandMantener() {
		Speedometer speedometer = new Speedometer();
		CruiseControl cruiseControl = new CruiseControl(speedometer);
		cruiseControl.setSpeedSet(100);
		speedometer.setCurrentSpeed(100);
		String result = cruiseControl.nextCommand("Acelerar");
		assertEquals("Mantenga velocidad", result);
	}
}
