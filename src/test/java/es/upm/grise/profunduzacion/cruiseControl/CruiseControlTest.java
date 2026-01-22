package es.upm.grise.profunduzacion.cruiseControl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.CruiseControl.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.cruiseControl.CruiseControl.SpeedSetAboveSpeedLimitException;
class CruiseControlTest {

	@Test
    public void testConstructorInitializesToNull() {
        CruiseControl cc = new CruiseControl(null);
        assertNull(cc.getSpeedSet());
        assertNull(cc.getSpeedLimit());
    }

    @Test
    public void testSetSpeedSetPositive() {
        CruiseControl cc = new CruiseControl(null);
        cc.setSpeedSet(50);
        assertEquals(50, cc.getSpeedSet());
    }

    @Test
    public void testSetSpeedSetZeroThrowsException() {
        CruiseControl cc = new CruiseControl(null);
        assertThrows(IncorrectSpeedSetException.class, () -> cc.setSpeedSet(0));
    }

    @Test
    public void testSetSpeedSetNegativeThrowsException() {
        CruiseControl cc = new CruiseControl(null);
        assertThrows(IncorrectSpeedSetException.class, () -> cc.setSpeedSet(-10));
    }

    @Test
    public void testSetSpeedSetAboveLimitThrowsException() {
        CruiseControl cc = new CruiseControl(null);
        cc.setSpeedLimit(100);
        assertThrows(SpeedSetAboveSpeedLimitException.class, () -> cc.setSpeedSet(150));
    }

    @Test
    public void testSetSpeedSetWithinLimit() {
        CruiseControl cc = new CruiseControl(null);
        cc.setSpeedLimit(100);
        cc.setSpeedSet(80);
        assertEquals(80, cc.getSpeedSet());
    }

    @Test
    public void testSetSpeedSetEqualToLimit() {
        CruiseControl cc = new CruiseControl(null);
        cc.setSpeedLimit(100);
        cc.setSpeedSet(100);
        assertEquals(100, cc.getSpeedSet());
    }

}
