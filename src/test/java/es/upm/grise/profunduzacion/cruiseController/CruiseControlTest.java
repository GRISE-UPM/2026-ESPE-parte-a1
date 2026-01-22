package es.upm.grise.profunduzacion.cruiseController;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class CruiseControlTest {

    @Test
    public void smokeTest() {
        Speedometer speedometer = new Speedometer();
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        assertNotNull(cruiseControl);
    }
}
