package com.marmanis.jMatplot.galleries.gallery.misc;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.misc gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class MiscGalleryTest {

    /** Verify AnchoredArtists creates a valid Figure. */
    @Test
    public void testAnchoredArtists() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.misc.AnchoredArtists().create();
        assertNotNull(fig, "AnchoredArtists.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AnchoredArtists should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourManual creates a valid Figure. */
    @Test
    public void testContourManual() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.misc.ContourManual().create();
        assertNotNull(fig, "ContourManual.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourManual should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify CustomProjection creates a valid Figure. */
    @Test
    public void testCustomProjection() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.misc.CustomProjection().create();
        assertNotNull(fig, "CustomProjection.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "CustomProjection should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify GeoDemo creates a valid Figure. */
    @Test
    public void testGeoDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.misc.GeoDemo().create();
        assertNotNull(fig, "GeoDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "GeoDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PackedBubbles creates a valid Figure. */
    @Test
    public void testPackedBubbles() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.misc.PackedBubbles().create();
        assertNotNull(fig, "PackedBubbles.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PackedBubbles should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify RasterizationDemo creates a valid Figure. */
    @Test
    public void testRasterizationDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.misc.RasterizationDemo().create();
        assertNotNull(fig, "RasterizationDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "RasterizationDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TableDemo creates a valid Figure. */
    @Test
    public void testTableDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.misc.TableDemo().create();
        assertNotNull(fig, "TableDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TableDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
