package com.marmanis.jMatplot.galleries.gallery.widgets;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.widgets gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class WidgetsGalleryTest {

    /** Verify AnnotatedCursor creates a valid Figure. */
    @Test
    public void testAnnotatedCursor() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.AnnotatedCursor().create();
        assertNotNull(fig, "AnnotatedCursor.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AnnotatedCursor should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ButtonsDemo creates a valid Figure. */
    @Test
    public void testButtonsDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.ButtonsDemo().create();
        assertNotNull(fig, "ButtonsDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ButtonsDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify CheckboxDemo creates a valid Figure. */
    @Test
    public void testCheckboxDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.CheckboxDemo().create();
        assertNotNull(fig, "CheckboxDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "CheckboxDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify MulticursorDemo creates a valid Figure. */
    @Test
    public void testMulticursorDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.MulticursorDemo().create();
        assertNotNull(fig, "MulticursorDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "MulticursorDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PolygonSelector creates a valid Figure. */
    @Test
    public void testPolygonSelector() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.PolygonSelector().create();
        assertNotNull(fig, "PolygonSelector.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PolygonSelector should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify RadioButtonsDemo creates a valid Figure. */
    @Test
    public void testRadioButtonsDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.RadioButtonsDemo().create();
        assertNotNull(fig, "RadioButtonsDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "RadioButtonsDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify RangeSlider creates a valid Figure. */
    @Test
    public void testRangeSlider() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.RangeSlider().create();
        assertNotNull(fig, "RangeSlider.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "RangeSlider should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify RectangleSel creates a valid Figure. */
    @Test
    public void testRectangleSel() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.RectangleSel().create();
        assertNotNull(fig, "RectangleSel.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "RectangleSel should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SliderDemo creates a valid Figure. */
    @Test
    public void testSliderDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.SliderDemo().create();
        assertNotNull(fig, "SliderDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SliderDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SpanSelectorDemo creates a valid Figure. */
    @Test
    public void testSpanSelectorDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.SpanSelectorDemo().create();
        assertNotNull(fig, "SpanSelectorDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SpanSelectorDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TextboxDemo creates a valid Figure. */
    @Test
    public void testTextboxDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.widgets.TextboxDemo().create();
        assertNotNull(fig, "TextboxDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TextboxDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
