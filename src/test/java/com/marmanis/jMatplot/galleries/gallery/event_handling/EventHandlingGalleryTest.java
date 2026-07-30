package com.marmanis.jMatplot.galleries.gallery.event_handling;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.event_handling gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class EventHandlingGalleryTest {

    /** Verify CloseEvent creates a valid Figure. */
    @Test
    public void testCloseEvent() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.event_handling.CloseEvent().create();
        assertNotNull(fig, "CloseEvent.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "CloseEvent should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify CrosshairCursor creates a valid Figure. */
    @Test
    public void testCrosshairCursor() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.event_handling.CrosshairCursor().create();
        assertNotNull(fig, "CrosshairCursor.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "CrosshairCursor should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify DataBrowser creates a valid Figure. */
    @Test
    public void testDataBrowser() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.event_handling.DataBrowser().create();
        assertNotNull(fig, "DataBrowser.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "DataBrowser should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify FigureAxesEnter creates a valid Figure. */
    @Test
    public void testFigureAxesEnter() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.event_handling.FigureAxesEnter().create();
        assertNotNull(fig, "FigureAxesEnter.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "FigureAxesEnter should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify KeypressDemo creates a valid Figure. */
    @Test
    public void testKeypressDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.event_handling.KeypressDemo().create();
        assertNotNull(fig, "KeypressDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "KeypressDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify LassoDemo creates a valid Figure. */
    @Test
    public void testLassoDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.event_handling.LassoDemo().create();
        assertNotNull(fig, "LassoDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "LassoDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify MouseMove creates a valid Figure. */
    @Test
    public void testMouseMove() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.event_handling.MouseMove().create();
        assertNotNull(fig, "MouseMove.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "MouseMove should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PickEventDemo creates a valid Figure. */
    @Test
    public void testPickEventDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.event_handling.PickEventDemo().create();
        assertNotNull(fig, "PickEventDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PickEventDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
