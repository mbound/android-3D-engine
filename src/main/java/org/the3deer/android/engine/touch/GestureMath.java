package org.the3deer.android.engine.touch;

/** Angle deltas in radians, including crossings of the +/- pi seam. */
final class GestureMath {
    private GestureMath() {}
    static double angleDelta(double previous, double current) {
        return Math.atan2(Math.sin(current - previous), Math.cos(current - previous));
    }
}
