package com.marmanis.jMatplot.galleries.gallery.ticks;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.ticks gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class TicksGalleryTest {

    /** Verify AutoTicks creates a valid Figure. */
    @Test
    public void testAutoTicks() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.ticks.AutoTicks().create();
        assertNotNull(fig, "AutoTicks.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AutoTicks should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ColorbarTickLabeling creates a valid Figure. */
    @Test
    public void testColorbarTickLabeling() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.ticks.ColorbarTickLabeling().create();
        assertNotNull(fig, "ColorbarTickLabeling.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ColorbarTickLabeling should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify DateConcise creates a valid Figure. */
    @Test
    public void testDateConcise() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.ticks.DateConcise().create();
        assertNotNull(fig, "DateConcise.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "DateConcise should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify GranularityDemo creates a valid Figure. */
    @Test
    public void testGranularityDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.ticks.GranularityDemo().create();
        assertNotNull(fig, "GranularityDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "GranularityDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify LogDemoTicks creates a valid Figure. */
    @Test
    public void testLogDemoTicks() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.ticks.LogDemoTicks().create();
        assertNotNull(fig, "LogDemoTicks.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "LogDemoTicks should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TickFormatters creates a valid Figure. */
    @Test
    public void testTickFormatters() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.ticks.TickFormatters().create();
        assertNotNull(fig, "TickFormatters.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TickFormatters should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TickLabelValues creates a valid Figure. */
    @Test
    public void testTickLabelValues() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.ticks.TickLabelValues().create();
        assertNotNull(fig, "TickLabelValues.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TickLabelValues should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TickRotation creates a valid Figure. */
    @Test
    public void testTickRotation() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.ticks.TickRotation().create();
        assertNotNull(fig, "TickRotation.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TickRotation should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
