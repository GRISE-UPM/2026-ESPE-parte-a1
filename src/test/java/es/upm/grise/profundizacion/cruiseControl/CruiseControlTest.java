package es.upm.grise.profundizacion.cruiseControl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import es.upm.grise.profundizacion.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.SpeedSetAboveSpeedLimitException;
import es.upm.grise.profundizacion.Response;

public class CruiseControlTest {
    
    private CruiseControl cruiseControl;
    private Speedometer speedometer;
    
    @BeforeEach
    public void setUp() {
        cruiseControl = new CruiseControl();
        speedometer = new Speedometer();
    }
    
    @Test
    public void testInicializacionCorrecta() {
        assertNull(cruiseControl.getSpeedSet());
        assertNull(cruiseControl.getSpeedLimit());
        assertTrue(cruiseControl.isEnabled());
    }
    
    @Test
    public void testSetSpeedSetValido() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedSet(100);
        assertEquals(100, cruiseControl.getSpeedSet());
    }
    
    @Test
    public void testSpeedSetCeroLanzaExcepcion() {
        assertThrows(IncorrectSpeedSetException.class, () -> {
            cruiseControl.setSpeedSet(0);
        });
    }
    
    @Test
    public void testSpeedSetNegativoLanzaExcepcion() {
        assertThrows(IncorrectSpeedSetException.class, () -> {
            cruiseControl.setSpeedSet(-50);
        });
    }
    
    @Test
    public void testSpeedSetMinimoValido() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedSet(1);
        assertEquals(1, cruiseControl.getSpeedSet());
    }
    
    @Test
    public void testSpeedSetSuperaLimite() {
        cruiseControl.setSpeedLimit(100);
        assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
            cruiseControl.setSpeedSet(120);
        });
    }
    
    @Test
    public void testSpeedSetIgualALimite() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedLimit(100);
        cruiseControl.setSpeedSet(100);
        assertEquals(100, cruiseControl.getSpeedSet());
    }
    
    @Test
    public void testSpeedSetMenorQueLimite() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedLimit(120);
        cruiseControl.setSpeedSet(100);
        assertEquals(100, cruiseControl.getSpeedSet());
    }
    
    @Test
    public void testSetSpeedLimit() {
        cruiseControl.setSpeedLimit(120);
        assertEquals(120, cruiseControl.getSpeedLimit());
    }
    
    @Test
    public void testCambiarSpeedLimit() {
        cruiseControl.setSpeedLimit(100);
        assertEquals(100, cruiseControl.getSpeedLimit());
        
        cruiseControl.setSpeedLimit(150);
        assertEquals(150, cruiseControl.getSpeedLimit());
    }
    
    @Test
    public void testNextCommandAcelerar() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedSet(100);
        speedometer.setCurrentSpeed(80);
        
        assertEquals(Response.ACCELERATE, cruiseControl.nextCommand(speedometer));
    }
    
    @Test
    public void testNextCommandDesacelerar() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedSet(100);
        speedometer.setCurrentSpeed(120);
        
        assertEquals(Response.DECELERATE, cruiseControl.nextCommand(speedometer));
    }
    
    @Test
    public void testNextCommandMantener() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedSet(100);
        speedometer.setCurrentSpeed(100);
        
        assertEquals(Response.MAINTAIN, cruiseControl.nextCommand(speedometer));
    }
    
    @Test
    public void testNextCommandSinSpeedSet() {
        speedometer.setCurrentSpeed(100);
        
        assertEquals(Response.DISABLED, cruiseControl.nextCommand(speedometer));
    }
    
    @Test
    public void testDisable() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedSet(100);
        cruiseControl.disable();
        
        assertFalse(cruiseControl.isEnabled());
        assertNull(cruiseControl.getSpeedSet());
    }
    
    @Test
    public void testNextCommandDespuesDeDisable() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedSet(100);
        speedometer.setCurrentSpeed(80);
        cruiseControl.disable();
        
        assertEquals(Response.DISABLED, cruiseControl.nextCommand(speedometer));
    }
    
    @Test
    public void testCambiarSpeedSetMultiplesVeces() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedSet(80);
        assertEquals(80, cruiseControl.getSpeedSet());
        
        cruiseControl.setSpeedSet(100);
        assertEquals(100, cruiseControl.getSpeedSet());
        
        cruiseControl.setSpeedSet(60);
        assertEquals(60, cruiseControl.getSpeedSet());
    }
    
    @Test
    public void testEscenarioCompleto() 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        cruiseControl.setSpeedLimit(130);
        
        cruiseControl.setSpeedSet(100);
        
        speedometer.setCurrentSpeed(80);
        assertEquals(Response.ACCELERATE, cruiseControl.nextCommand(speedometer));
        
        speedometer.setCurrentSpeed(100);
        assertEquals(Response.MAINTAIN, cruiseControl.nextCommand(speedometer));
        
        speedometer.setCurrentSpeed(110);
        assertEquals(Response.DECELERATE, cruiseControl.nextCommand(speedometer));
        
        cruiseControl.disable();
        assertEquals(Response.DISABLED, cruiseControl.nextCommand(speedometer));
    }
}
