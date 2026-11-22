package com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.subplots_axes_and_figures gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class SubplotsAxesFiguresGalleryTest {

    /** Verify MultipleSubplots creates a valid Figure. */
    @Test
    public void testMultipleSubplots() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.MultipleSubplots().create();
        assertNotNull(fig, "MultipleSubplots.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "MultipleSubplots should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify AlignedLabels creates a valid Figure. */
    @Test
    public void testAlignedLabels() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.AlignedLabels().create();
        assertNotNull(fig, "AlignedLabels.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AlignedLabels should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify AxesDemo creates a valid Figure. */
    @Test
    public void testAxesDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.AxesDemo().create();
        assertNotNull(fig, "AxesDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AxesDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify BrokenAxis creates a valid Figure. */
    @Test
    public void testBrokenAxis() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.BrokenAxis().create();
        assertNotNull(fig, "BrokenAxis.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BrokenAxis should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify DemoGridSpec creates a valid Figure. */
    @Test
    public void testDemoGridSpec() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.DemoGridSpec().create();
        assertNotNull(fig, "DemoGridSpec.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "DemoGridSpec should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify FigureTitle creates a valid Figure. */
    @Test
    public void testFigureTitle() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.FigureTitle().create();
        assertNotNull(fig, "FigureTitle.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "FigureTitle should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify InsetAxes creates a valid Figure. */
    @Test
    public void testInsetAxes() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.InsetAxes().create();
        assertNotNull(fig, "InsetAxes.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "InsetAxes should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify MosaicSubplots creates a valid Figure. */
    @Test
    public void testMosaicSubplots() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.MosaicSubplots().create();
        assertNotNull(fig, "MosaicSubplots.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "MosaicSubplots should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SecondaryAxis creates a valid Figure. */
    @Test
    public void testSecondaryAxis() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.SecondaryAxis().create();
        assertNotNull(fig, "SecondaryAxis.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SecondaryAxis should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ShareAxisDemo creates a valid Figure. */
    @Test
    public void testShareAxisDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.ShareAxisDemo().create();
        assertNotNull(fig, "ShareAxisDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ShareAxisDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TwinAxes creates a valid Figure. */
    @Test
    public void testTwinAxes() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.TwinAxes().create();
        assertNotNull(fig, "TwinAxes.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TwinAxes should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ZoomInsetAxes creates a valid Figure. */
    @Test
    public void testZoomInsetAxes() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures.ZoomInsetAxes().create();
        assertNotNull(fig, "ZoomInsetAxes.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ZoomInsetAxes should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
