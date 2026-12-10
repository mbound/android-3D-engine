package org.the3deer.android.engine.camera;

import org.junit.Test;
import org.the3deer.android.engine.model.Camera;
import org.the3deer.android.engine.model.OrthographicProjection;
import org.the3deer.android.engine.model.PerspectiveProjection;
import org.the3deer.android.engine.model.Screen;
import static org.junit.Assert.*;

public class CameraNavigationTest {
    private static final float EPS = 1e-4f;
    private Camera camera() {
        return new Camera("test", 0,0,10, 0,0,0, 0,1,0);
    }
    @Test public void perspectivePanMovesPositionAndViewTogether() {
        Camera c = camera();
        c.setProjection(new PerspectiveProjection(60, 2, 0.1f, 1000));
        assertTrue(CameraNavigation.pan(c, new Screen(2000,1000),100,50));
        float world = (float)(20*Math.tan(Math.PI/6)/1000);
        assertEquals(-100*world,c.getPos()[0],EPS);
        assertEquals(c.getPos()[0],c.getView()[0],EPS);
        assertEquals(50*world,c.getView()[1],EPS);
        assertEquals(10,c.getPos()[2]-c.getView()[2],EPS);
    }
    @Test public void orthographicPanUsesMagnification() {
        Camera c = camera();
        c.setProjection(new OrthographicProjection(5,5,0.1f,100));
        assertTrue(CameraNavigation.pan(c,new Screen(2000,1000),100,50));
        assertEquals(-1,c.getView()[0],EPS);
        assertEquals(0.5,c.getView()[1],EPS);
    }
    @Test public void rollKeepsEyeAndTargetAndCompletesFullTurn() {
        Camera c = camera();
        assertTrue(CameraNavigation.roll(c,(float)(Math.PI/2)));
        assertEquals(1,c.getUp()[0],EPS);
        assertEquals(0,c.getUp()[1],EPS);
        assertEquals(10,c.getPos()[2],EPS);
        assertEquals(0,c.getView()[2],EPS);
        for(int i=0;i<3;i++) assertTrue(CameraNavigation.roll(c,(float)(Math.PI/2)));
        assertEquals(0,c.getUp()[0],EPS);
        assertEquals(1,c.getUp()[1],EPS);
    }
}
