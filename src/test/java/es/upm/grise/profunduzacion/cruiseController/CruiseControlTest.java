package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;

class CruiseControlTest {
	
	@Test
    public void smokeTest() {
        new CruiseControlTest(100);
    }

    @Test
    public void speedTest(){
        CruiseControl control = new CruiseControl(100);
        assertEquals(100, control.setSpeedLimit(100), 0.01);
    }
	
}
