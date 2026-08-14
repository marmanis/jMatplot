package org.marmanis.jMatplot.galleries.gallery.specialty_plots;

import org.marmanis.jMatplot.core.Figure;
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
        Figure fig = new AdvancedHillshading().create();
        assertNotNull(fig, "AdvancedHillshading.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AdvancedHillshading should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify RadarChart creates a valid Figure. */
    @Test
    public void testRadarChart() {
        Figure fig = new RadarChart().create();
        assertNotNull(fig, "RadarChart.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "RadarChart should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SankeyBasics creates a valid Figure. */
    @Test
    public void testSankeyBasics() {
        Figure fig = new SankeyBasics().create();
        assertNotNull(fig, "SankeyBasics.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SankeyBasics should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TopographicHillshade creates a valid Figure. */
    @Test
    public void testTopographicHillshade() {
        Figure fig = new TopographicHillshade().create();
        assertNotNull(fig, "TopographicHillshade.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TopographicHillshade should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SkewTDiagram creates a valid Figure. */
    @Test
    public void testSkewTDiagram() {
        Figure fig = new SkewTDiagram().create();
        assertNotNull(fig, "SkewTDiagram.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SkewTDiagram should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
