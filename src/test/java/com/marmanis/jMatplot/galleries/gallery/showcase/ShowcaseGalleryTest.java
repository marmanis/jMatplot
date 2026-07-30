package com.marmanis.jMatplot.galleries.gallery.showcase;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.showcase gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class ShowcaseGalleryTest {

    /** Verify Anatomy creates a valid Figure. */
    @Test
    public void testAnatomy() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.showcase.Anatomy().create();
        assertNotNull(fig, "Anatomy.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Anatomy should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Integral creates a valid Figure. */
    @Test
    public void testIntegral() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.showcase.Integral().create();
        assertNotNull(fig, "Integral.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Integral should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Stocks creates a valid Figure. */
    @Test
    public void testStocks() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.showcase.Stocks().create();
        assertNotNull(fig, "Stocks.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Stocks should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify Mandelbrot creates a valid Figure. */
    @Test
    public void testMandelbrot() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.showcase.Mandelbrot().create();
        assertNotNull(fig, "Mandelbrot.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Mandelbrot should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
