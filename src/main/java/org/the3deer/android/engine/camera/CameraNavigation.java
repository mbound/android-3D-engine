package org.the3deer.android.engine.camera;

import org.the3deer.android.engine.model.Camera;
import org.the3deer.android.engine.model.OrthographicProjection;
import org.the3deer.android.engine.model.Projection;
import org.the3deer.android.engine.model.Screen;

/** Shared screen-space camera translation and optical-axis rotation. */
final class CameraNavigation {
    private CameraNavigation() {}
    private static double length(float[] v) {
        return Math.sqrt((double)v[0]*v[0]+(double)v[1]*v[1]+(double)v[2]*v[2]);
    }
    private static float[] unit(float[] v) {
        double n = length(v);
        if (!Double.isFinite(n) || n < 1e-12) return null;
        return new float[]{(float)(v[0]/n),(float)(v[1]/n),(float)(v[2]/n)};
    }
    private static float[] cross(float[] a,float[] b) {
        return new float[]{a[1]*b[2]-a[2]*b[1],a[2]*b[0]-a[0]*b[2],a[0]*b[1]-a[1]*b[0]};
    }
    private static float[] look(Camera c) {
        float[] p=c.getPos(), v=c.getView();
        return new float[]{v[0]-p[0],v[1]-p[1],v[2]-p[2]};
    }
    static boolean pan(Camera c, Screen screen, float dx, float dy) {
        if (c == null || screen == null || screen.getHeight() <= 0 || screen.getWidth() <= 0) return false;
        float[] direction=look(c), forward=unit(direction);
        if (forward == null) return false;
        float[] right=unit(cross(forward,c.getUp()));
        if (right == null) return false;
        float[] up=cross(right,forward);
        Projection projection=c.getProjection();
        double sx,sy;
        if (projection instanceof OrthographicProjection) {
            OrthographicProjection o=(OrthographicProjection)projection;
            double aspect=o.getAspectRatio();
            if (!(aspect > 0)) aspect=(double)screen.getWidth()/screen.getHeight();
            sx=2*o.getXmag()*aspect/screen.getWidth();
            sy=2*o.getYmag()/screen.getHeight();
        } else {
            sy=2*length(direction)*Math.tan(Math.toRadians(projection.getFov()/2.0))/screen.getHeight();
            sx=sy;
        }
        if (!Double.isFinite(sx) || !Double.isFinite(sy)) return false;
        for(int i=0;i<3;i++) {
            float delta=(float)(-right[i]*dx*sx+up[i]*dy*sy);
            c.getPos()[i]+=delta;
            c.getView()[i]+=delta;
        }
        c.refresh();
        return true;
    }
    static boolean roll(Camera c,float angle) {
        if (c == null || !Float.isFinite(angle)) return false;
        float[] forward=unit(look(c));
        if (forward == null) return false;
        float[] right=unit(cross(forward,c.getUp()));
        if (right == null) return false;
        float[] up=cross(right,forward);
        for(int i=0;i<3;i++) c.getUp()[i]=(float)(up[i]*Math.cos(angle)-right[i]*Math.sin(angle));
        c.refresh();
        return true;
    }
}
