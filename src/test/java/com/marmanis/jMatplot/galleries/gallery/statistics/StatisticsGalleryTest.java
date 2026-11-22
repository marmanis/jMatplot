package com.marmanis.jMatplot.galleries.gallery.statistics;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.statistics gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class StatisticsGalleryTest {

    /** Verify ErrorbarFunction creates a valid Figure. */
    @Test
    public void testErrorbarFunction() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.ErrorbarFunction().create();
        assertNotNull(fig, "ErrorbarFunction.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ErrorbarFunction should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ErrorbarLimits creates a valid Figure. */
    @Test
    public void testErrorbarLimits() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.ErrorbarLimits().create();
        assertNotNull(fig, "ErrorbarLimits.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ErrorbarLimits should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify HistPlotGallery creates a valid Figure. */
    @Test
    public void testHistPlotGallery() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.HistPlotGallery().create();
        assertNotNull(fig, "HistPlotGallery.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "HistPlotGallery should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify HistCumulative creates a valid Figure. */
    @Test
    public void testHistCumulative() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.HistCumulative().create();
        assertNotNull(fig, "HistCumulative.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "HistCumulative should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify HistNormalized creates a valid Figure. */
    @Test
    public void testHistNormalized() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.HistNormalized().create();
        assertNotNull(fig, "HistNormalized.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "HistNormalized should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Histogram2dDemo creates a valid Figure. */
    @Test
    public void testHistogram2dDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.Histogram2dDemo().create();
        assertNotNull(fig, "Histogram2dDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Histogram2dDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify BoxplotColor creates a valid Figure. */
    @Test
    public void testBoxplotColor() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.BoxplotColor().create();
        assertNotNull(fig, "BoxplotColor.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BoxplotColor should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify BoxplotDemo creates a valid Figure. */
    @Test
    public void testBoxplotDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.BoxplotDemo().create();
        assertNotNull(fig, "BoxplotDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BoxplotDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify BoxplotVsViolin creates a valid Figure. */
    @Test
    public void testBoxplotVsViolin() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.BoxplotVsViolin().create();
        assertNotNull(fig, "BoxplotVsViolin.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BoxplotVsViolin should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify CustomizedViolin creates a valid Figure. */
    @Test
    public void testCustomizedViolin() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.CustomizedViolin().create();
        assertNotNull(fig, "CustomizedViolin.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "CustomizedViolin should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ConfidenceEllipse creates a valid Figure. */
    @Test
    public void testConfidenceEllipse() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.ConfidenceEllipse().create();
        assertNotNull(fig, "ConfidenceEllipse.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ConfidenceEllipse should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ViolinplotDemo creates a valid Figure. */
    @Test
    public void testViolinplotDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.statistics.ViolinplotDemo().create();
        assertNotNull(fig, "ViolinplotDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ViolinplotDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
