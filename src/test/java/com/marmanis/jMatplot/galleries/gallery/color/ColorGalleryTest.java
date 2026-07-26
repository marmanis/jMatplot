package com.marmanis.jMatplot.galleries.gallery.color;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.color gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class ColorGalleryTest {

    /** Verify ColorDemo creates a valid Figure. */
    @Test
    public void testColorDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.color.ColorDemo().create();
        assertNotNull(fig, "ColorDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ColorDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ColormapReference creates a valid Figure. */
    @Test
    public void testColormapReference() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.color.ColormapReference().create();
        assertNotNull(fig, "ColormapReference.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ColormapReference should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ColorNames creates a valid Figure. */
    @Test
    public void testColorNames() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.color.ColorNames().create();
        assertNotNull(fig, "ColorNames.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ColorNames should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify CustomColormap creates a valid Figure. */
    @Test
    public void testCustomColormap() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.color.CustomColormap().create();
        assertNotNull(fig, "CustomColormap.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "CustomColormap should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
