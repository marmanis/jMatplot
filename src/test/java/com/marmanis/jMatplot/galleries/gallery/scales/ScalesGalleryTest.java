package com.marmanis.jMatplot.galleries.gallery.scales;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.scales gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class ScalesGalleryTest {

    /** Verify ScalesOverview creates a valid Figure. */
    @Test
    public void testScalesOverview() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.scales.ScalesOverview().create();
        assertNotNull(fig, "ScalesOverview.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ScalesOverview should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify LogitScale creates a valid Figure. */
    @Test
    public void testLogitScale() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.scales.LogitScale().create();
        assertNotNull(fig, "LogitScale.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "LogitScale should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SymlogDemo creates a valid Figure. */
    @Test
    public void testSymlogDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.scales.SymlogDemo().create();
        assertNotNull(fig, "SymlogDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SymlogDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
