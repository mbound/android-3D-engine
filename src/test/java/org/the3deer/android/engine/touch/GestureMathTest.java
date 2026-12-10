package org.the3deer.android.engine.touch;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class GestureMathTest {
    @Test public void wrapsBothWays() {
        assertEquals(Math.toRadians(2), GestureMath.angleDelta(Math.toRadians(179),Math.toRadians(-179)),1e-9);
        assertEquals(Math.toRadians(-2), GestureMath.angleDelta(Math.toRadians(-179),Math.toRadians(179)),1e-9);
    }
    @Test public void ninetyDegreeTwist() {
        assertEquals(Math.PI/2, GestureMath.angleDelta(0,Math.PI/2),1e-9);
        assertEquals(0, GestureMath.angleDelta(1,1),1e-9);
    }
}
