package com.marmanis.jMatplot.galleries.gallery.style_sheets;

import com.marmanis.jMatplot.core.Figure;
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
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.style_sheets.BmhStyle().create();
        assertNotNull(fig, "BmhStyle.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BmhStyle should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify DarkStyle creates a valid Figure. */
    @Test
    public void testDarkStyle() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.style_sheets.DarkStyle().create();
        assertNotNull(fig, "DarkStyle.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "DarkStyle should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify GrayscaleStyle creates a valid Figure. */
    @Test
    public void testGrayscaleStyle() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.style_sheets.GrayscaleStyle().create();
        assertNotNull(fig, "GrayscaleStyle.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "GrayscaleStyle should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify StyleSheetsRef creates a valid Figure. */
    @Test
    public void testStyleSheetsRef() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.style_sheets.StyleSheetsRef().create();
        assertNotNull(fig, "StyleSheetsRef.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "StyleSheetsRef should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
