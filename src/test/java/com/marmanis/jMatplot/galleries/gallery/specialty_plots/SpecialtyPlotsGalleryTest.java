package com.marmanis.jMatplot.galleries.gallery.specialty_plots;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.specialty_plots gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class SpecialtyPlotsGalleryTest {

    /** Verify AdvancedHillshading creates a valid Figure. */
    @Test
    public void testAdvancedHillshading() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.specialty_plots.AdvancedHillshading().create();
        assertNotNull(fig, "AdvancedHillshading.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AdvancedHillshading should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify RadarChart creates a valid Figure. */
    @Test
    public void testRadarChart() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.specialty_plots.RadarChart().create();
        assertNotNull(fig, "RadarChart.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "RadarChart should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SankeyBasics creates a valid Figure. */
    @Test
    public void testSankeyBasics() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.specialty_plots.SankeyBasics().create();
        assertNotNull(fig, "SankeyBasics.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SankeyBasics should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TopographicHillshade creates a valid Figure. */
    @Test
    public void testTopographicHillshade() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.specialty_plots.TopographicHillshade().create();
        assertNotNull(fig, "TopographicHillshade.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TopographicHillshade should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SkewTDiagram creates a valid Figure. */
    @Test
    public void testSkewTDiagram() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.specialty_plots.SkewTDiagram().create();
        assertNotNull(fig, "SkewTDiagram.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SkewTDiagram should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
