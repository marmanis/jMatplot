package com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.pie_and_polar_charts gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class PiePolarChartsGalleryTest {

    /** Verify PieFeatures creates a valid Figure. */
    @Test
    public void testPieFeatures() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.PieFeatures().create();
        assertNotNull(fig, "PieFeatures.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PieFeatures should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PieAndDonut creates a valid Figure. */
    @Test
    public void testPieAndDonut() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.PieAndDonut().create();
        assertNotNull(fig, "PieAndDonut.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PieAndDonut should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify NestedPie creates a valid Figure. */
    @Test
    public void testNestedPie() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.NestedPie().create();
        assertNotNull(fig, "NestedPie.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "NestedPie should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PieDemo2 creates a valid Figure. */
    @Test
    public void testPieDemo2() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.PieDemo2().create();
        assertNotNull(fig, "PieDemo2.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PieDemo2 should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PolarBar creates a valid Figure. */
    @Test
    public void testPolarBar() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.PolarBar().create();
        assertNotNull(fig, "PolarBar.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PolarBar should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PolarDemo creates a valid Figure. */
    @Test
    public void testPolarDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.PolarDemo().create();
        assertNotNull(fig, "PolarDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PolarDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PolarLegend creates a valid Figure. */
    @Test
    public void testPolarLegend() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.PolarLegend().create();
        assertNotNull(fig, "PolarLegend.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PolarLegend should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PolarScatter creates a valid Figure. */
    @Test
    public void testPolarScatter() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.PolarScatter().create();
        assertNotNull(fig, "PolarScatter.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PolarScatter should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PolarTicks creates a valid Figure. */
    @Test
    public void testPolarTicks() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts.PolarTicks().create();
        assertNotNull(fig, "PolarTicks.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PolarTicks should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
