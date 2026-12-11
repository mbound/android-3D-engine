package org.the3deer.android.engine.model;
import org.junit.Test;
import static org.junit.Assert.*;
public class ComponentVisibilityTest {
    @Test public void filterPreservesBaseVisibility() {
        Object3D o = new Object3D();
        assertTrue(o.isVisible());
        o.setComponentVisible(false);
        assertFalse(o.isVisible());
        o.setComponentVisible(true);
        assertTrue(o.isVisible());
        o.setVisible(false);
        o.setComponentVisible(false);
        o.setComponentVisible(true);
        assertFalse(o.isVisible());
    }
    @Test public void parentBoundMeshRespectsOwnAndParentFilter() {
        Object3D parent = new Object3D(), child = new Object3D();
        child.setParent(parent).setParentBound(true);
        child.setComponentVisible(false);
        assertFalse(child.isVisible());
        child.setComponentVisible(true);
        parent.setComponentVisible(false);
        assertFalse(child.isVisible());
        parent.setComponentVisible(true);
        assertTrue(child.isVisible());
    }
}
