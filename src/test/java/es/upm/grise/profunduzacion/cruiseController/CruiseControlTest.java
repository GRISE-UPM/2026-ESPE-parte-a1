package es.upm.grise.profunduzacion.cruiseController;
import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CruiseControlTest {
	
	@Test
    public void smokeTest() {}
	
    @Test
    public void testVelocidadAdmitida() {
        Speedometer speedometer = new Speedometer();
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        cruiseControl.setSpeedSet(100);
        assertEquals(100, cruiseControl.getSpeedSet());
    }

    @Test
    public void testVelocidadNoAdmitida() {
     Speedometer speedometer = new Speedometer();
     CruiseControl cruiseControl = new CruiseControl(speedometer);
     assertThrows(RuntimeException.class, () -> cruiseControl.setSpeedSet(0));
    }

    @Test 
    public void testVelocidadNegativa() {
     Speedometer speedometer = new Speedometer();
     CruiseControl cruiseControl = new CruiseControl(speedometer);
     assertThrows(RuntimeException.class, () -> cruiseControl.setSpeedSet(-50));
    }

    @Test
    public void testVelocidadCero() {
     Speedometer speedometer = new Speedometer();
     CruiseControl cruiseControl = new CruiseControl(speedometer);
      assertThrows(RuntimeException.class, () -> cruiseControl.setSpeedSet(0));
    }
    @Test
    public void testSinLimiteVelocidad() {
           Speedometer speedometer = new Speedometer();
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        cruiseControl.setSpeedSet(100);
        cruiseControl.setSpeedLimit(100);
        assertEquals(100, cruiseControl.getSpeedLimit());
    }
    @Test
    public void testLimitedeVelocidadIgualVelocidadSet() {
        Speedometer speedometer = new Speedometer();
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        cruiseControl.setSpeedSet(100);
        cruiseControl.setSpeedLimit(100);
        assertEquals(100, cruiseControl.getSpeedLimit());
    }
    @Test
    public void testLimitedeVelocidadMayorVelocidadSet() {
        Speedometer speedometer = new Speedometer();
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        cruiseControl.setSpeedLimit(100);
        assertThrows(RuntimeException.class, () -> cruiseControl.setSpeedSet(150));
    }

}
