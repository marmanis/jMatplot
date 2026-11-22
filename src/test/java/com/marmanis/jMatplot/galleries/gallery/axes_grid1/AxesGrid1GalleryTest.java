package com.marmanis.jMatplot.galleries.gallery.axes_grid1;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.axes_grid1 gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class AxesGrid1GalleryTest {

    /** Verify AnchoredDirArrow creates a valid Figure. */
    @Test
    public void testAnchoredDirArrow() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axes_grid1.AnchoredDirArrow().create();
        assertNotNull(fig, "AnchoredDirArrow.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AnchoredDirArrow should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify AxesDivider creates a valid Figure. */
    @Test
    public void testAxesDivider() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axes_grid1.AxesDivider().create();
        assertNotNull(fig, "AxesDivider.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AxesDivider should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify AxesGrid creates a valid Figure. */
    @Test
    public void testAxesGrid() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axes_grid1.AxesGrid().create();
        assertNotNull(fig, "AxesGrid.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AxesGrid should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify AxesRgb creates a valid Figure. */
    @Test
    public void testAxesRgb() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axes_grid1.AxesRgb().create();
        assertNotNull(fig, "AxesRgb.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AxesRgb should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Imagegrid creates a valid Figure. */
    @Test
    public void testImagegrid() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axes_grid1.Imagegrid().create();
        assertNotNull(fig, "Imagegrid.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Imagegrid should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify InsetLocator creates a valid Figure. */
    @Test
    public void testInsetLocator() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axes_grid1.InsetLocator().create();
        assertNotNull(fig, "InsetLocator.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "InsetLocator should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ParasiteAxes creates a valid Figure. */
    @Test
    public void testParasiteAxes() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axes_grid1.ParasiteAxes().create();
        assertNotNull(fig, "ParasiteAxes.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ParasiteAxes should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ScatterHistGrid creates a valid Figure. */
    @Test
    public void testScatterHistGrid() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axes_grid1.ScatterHistGrid().create();
        assertNotNull(fig, "ScatterHistGrid.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ScatterHistGrid should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
