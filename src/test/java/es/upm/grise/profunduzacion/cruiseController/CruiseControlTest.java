package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;

class CruiseControlTest {
	
	@Test
    public void smokeTest() {
      CruiseControl cc = new CruiseControl(new Speedometer());
      String str = cc.setSpeedSet(50);
      assertEquals("50", str);
    }
    
	
}
