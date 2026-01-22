package es.upm.grise.profunduzacion.cruiseController;

import org.junit.jupiter.api.Test;
import org.mockito.internal.matchers.NotNull;

import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import es.upm.grise.profundizacion.cruiseControl.CruiseControl;

class CruiseControlTest {
	
	@Test
    public void cruiseControl_creacionDelObjetoQueNoSeaNulo() {
        Speedometer speedometer = new Speedometer(10);
        CruiseControl cruiseControl = new CruiseControl(speedometer);

        
    }
	
}
