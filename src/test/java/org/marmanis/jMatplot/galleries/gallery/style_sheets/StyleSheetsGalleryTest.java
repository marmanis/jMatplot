package org.marmanis.jMatplot.galleries.gallery.style_sheets;

import org.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.style_sheets gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class StyleSheetsGalleryTest {

    /** Verify BmhStyle creates a valid Figure. */
    @Test
    public void testBmhStyle() {
        Figure fig = new BmhStyle().create();
        assertNotNull(fig, "BmhStyle.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BmhStyle should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify DarkStyle creates a valid Figure. */
    @Test
    public void testDarkStyle() {
        Figure fig = new DarkStyle().create();
        assertNotNull(fig, "DarkStyle.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "DarkStyle should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify GrayscaleStyle creates a valid Figure. */
    @Test
    public void testGrayscaleStyle() {
        Figure fig = new GrayscaleStyle().create();
        assertNotNull(fig, "GrayscaleStyle.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "GrayscaleStyle should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify StyleSheetsRef creates a valid Figure. */
    @Test
    public void testStyleSheetsRef() {
        Figure fig = new StyleSheetsRef().create();
        assertNotNull(fig, "StyleSheetsRef.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "StyleSheetsRef should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
