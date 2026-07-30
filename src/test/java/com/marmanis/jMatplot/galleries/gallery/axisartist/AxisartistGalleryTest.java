package com.marmanis.jMatplot.galleries.gallery.axisartist;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.axisartist gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class AxisartistGalleryTest {

    /** Verify AxisDirection creates a valid Figure. */
    @Test
    public void testAxisDirection() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axisartist.AxisDirection().create();
        assertNotNull(fig, "AxisDirection.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AxisDirection should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify CurvilinearGrid creates a valid Figure. */
    @Test
    public void testCurvilinearGrid() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axisartist.CurvilinearGrid().create();
        assertNotNull(fig, "CurvilinearGrid.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "CurvilinearGrid should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify FloatingAxes creates a valid Figure. */
    @Test
    public void testFloatingAxes() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axisartist.FloatingAxes().create();
        assertNotNull(fig, "FloatingAxes.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "FloatingAxes should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TicksInOut creates a valid Figure. */
    @Test
    public void testTicksInOut() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.axisartist.TicksInOut().create();
        assertNotNull(fig, "TicksInOut.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TicksInOut should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
