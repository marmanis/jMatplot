package com.marmanis.jMatplot.galleries.gallery.spines;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.spines gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class SpinesGalleryTest {

    /** Verify SpinesDemo creates a valid Figure. */
    @Test
    public void testSpinesDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.spines.SpinesDemo().create();
        assertNotNull(fig, "SpinesDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SpinesDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SpinesBounds creates a valid Figure. */
    @Test
    public void testSpinesBounds() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.spines.SpinesBounds().create();
        assertNotNull(fig, "SpinesBounds.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SpinesBounds should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SpinesDropped creates a valid Figure. */
    @Test
    public void testSpinesDropped() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.spines.SpinesDropped().create();
        assertNotNull(fig, "SpinesDropped.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SpinesDropped should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
