package com.marmanis.jMatplot.galleries.gallery.shapes_and_collections;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.shapes_and_collections gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class ShapesCollectionsGalleryTest {

    /** Verify ArrowGuide creates a valid Figure. */
    @Test
    public void testArrowGuide() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.shapes_and_collections.ArrowGuide().create();
        assertNotNull(fig, "ArrowGuide.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ArrowGuide should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify CollectionDemo creates a valid Figure. */
    @Test
    public void testCollectionDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.shapes_and_collections.CollectionDemo().create();
        assertNotNull(fig, "CollectionDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "CollectionDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify EllipseDemo creates a valid Figure. */
    @Test
    public void testEllipseDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.shapes_and_collections.EllipseDemo().create();
        assertNotNull(fig, "EllipseDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "EllipseDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify FancyBoxDemo creates a valid Figure. */
    @Test
    public void testFancyBoxDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.shapes_and_collections.FancyBoxDemo().create();
        assertNotNull(fig, "FancyBoxDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "FancyBoxDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify HatchDemo creates a valid Figure. */
    @Test
    public void testHatchDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.shapes_and_collections.HatchDemo().create();
        assertNotNull(fig, "HatchDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "HatchDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PathPatch creates a valid Figure. */
    @Test
    public void testPathPatch() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.shapes_and_collections.PathPatch().create();
        assertNotNull(fig, "PathPatch.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PathPatch should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify WedgesDemo creates a valid Figure. */
    @Test
    public void testWedgesDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.shapes_and_collections.WedgesDemo().create();
        assertNotNull(fig, "WedgesDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "WedgesDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify WindBarbs creates a valid Figure. */
    @Test
    public void testWindBarbs() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.shapes_and_collections.WindBarbs().create();
        assertNotNull(fig, "WindBarbs.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "WindBarbs should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
