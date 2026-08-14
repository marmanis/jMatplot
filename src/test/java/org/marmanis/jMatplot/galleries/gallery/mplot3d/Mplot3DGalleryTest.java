package org.marmanis.jMatplot.galleries.gallery.mplot3d;

import org.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.mplot3d gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class Mplot3DGalleryTest {

    /** Verify Plot2dData3d creates a valid Figure. */
    @Test
    public void testPlot2dData3d() {
        Figure fig = new Plot2dData3d().create();
        assertNotNull(fig, "Plot2dData3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Plot2dData3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify BarChart3d creates a valid Figure. */
    @Test
    public void testBarChart3d() {
        Figure fig = new BarChart3d().create();
        assertNotNull(fig, "BarChart3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BarChart3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourPlot3d creates a valid Figure. */
    @Test
    public void testContourPlot3d() {
        Figure fig = new ContourPlot3d().create();
        assertNotNull(fig, "ContourPlot3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourPlot3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourfPlot3d creates a valid Figure. */
    @Test
    public void testContourfPlot3d() {
        Figure fig = new ContourfPlot3d().create();
        assertNotNull(fig, "ContourfPlot3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourfPlot3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ErrorBar3d creates a valid Figure. */
    @Test
    public void testErrorBar3d() {
        Figure fig = new ErrorBar3d().create();
        assertNotNull(fig, "ErrorBar3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ErrorBar3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify LineCollection3d creates a valid Figure. */
    @Test
    public void testLineCollection3d() {
        Figure fig = new LineCollection3d().create();
        assertNotNull(fig, "LineCollection3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "LineCollection3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Mixed3d creates a valid Figure. */
    @Test
    public void testMixed3d() {
        Figure fig = new Mixed3d().create();
        assertNotNull(fig, "Mixed3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Mixed3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Quiver3d creates a valid Figure. */
    @Test
    public void testQuiver3d() {
        Figure fig = new Quiver3d().create();
        assertNotNull(fig, "Quiver3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Quiver3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Scatter3d creates a valid Figure. */
    @Test
    public void testScatter3d() {
        Figure fig = new Scatter3d().create();
        assertNotNull(fig, "Scatter3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Scatter3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Surface3d creates a valid Figure. */
    @Test
    public void testSurface3d() {
        Figure fig = new Surface3d().create();
        assertNotNull(fig, "Surface3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Surface3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Trisurf3d creates a valid Figure. */
    @Test
    public void testTrisurf3d() {
        Figure fig = new Trisurf3d().create();
        assertNotNull(fig, "Trisurf3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Trisurf3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Voxels3d creates a valid Figure. */
    @Test
    public void testVoxels3d() {
        Figure fig = new Voxels3d().create();
        assertNotNull(fig, "Voxels3d.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Voxels3d should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify WireframePlot creates a valid Figure. */
    @Test
    public void testWireframePlot() {
        Figure fig = new WireframePlot().create();
        assertNotNull(fig, "WireframePlot.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "WireframePlot should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
