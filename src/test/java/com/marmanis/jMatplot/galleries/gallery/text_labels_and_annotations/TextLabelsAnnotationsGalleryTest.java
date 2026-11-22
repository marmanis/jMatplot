package com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.text_labels_and_annotations gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class TextLabelsAnnotationsGalleryTest {

    /** Verify TextCommands creates a valid Figure. */
    @Test
    public void testTextCommands() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.TextCommands().create();
        assertNotNull(fig, "TextCommands.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TextCommands should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify AnnotationBasic creates a valid Figure. */
    @Test
    public void testAnnotationBasic() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.AnnotationBasic().create();
        assertNotNull(fig, "AnnotationBasic.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AnnotationBasic should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify AnnotationDemo creates a valid Figure. */
    @Test
    public void testAnnotationDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.AnnotationDemo().create();
        assertNotNull(fig, "AnnotationDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AnnotationDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ArrowDemoAnnotate creates a valid Figure. */
    @Test
    public void testArrowDemoAnnotate() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.ArrowDemoAnnotate().create();
        assertNotNull(fig, "ArrowDemoAnnotate.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ArrowDemoAnnotate should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify BboxDemo creates a valid Figure. */
    @Test
    public void testBboxDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.BboxDemo().create();
        assertNotNull(fig, "BboxDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BboxDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ColorbarDemo creates a valid Figure. */
    @Test
    public void testColorbarDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.ColorbarDemo().create();
        assertNotNull(fig, "ColorbarDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ColorbarDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify FancyArrow creates a valid Figure. */
    @Test
    public void testFancyArrow() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.FancyArrow().create();
        assertNotNull(fig, "FancyArrow.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "FancyArrow should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify FancyBbox creates a valid Figure. */
    @Test
    public void testFancyBbox() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.FancyBbox().create();
        assertNotNull(fig, "FancyBbox.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "FancyBbox should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify LegendDemo creates a valid Figure. */
    @Test
    public void testLegendDemo() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.LegendDemo().create();
        assertNotNull(fig, "LegendDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "LegendDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify MathText creates a valid Figure. */
    @Test
    public void testMathText() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.MathText().create();
        assertNotNull(fig, "MathText.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "MathText should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TextRotation creates a valid Figure. */
    @Test
    public void testTextRotation() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.TextRotation().create();
        assertNotNull(fig, "TextRotation.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TextRotation should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify WaterfallAnnotation creates a valid Figure. */
    @Test
    public void testWaterfallAnnotation() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.text_labels_and_annotations.WaterfallAnnotation().create();
        assertNotNull(fig, "WaterfallAnnotation.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "WaterfallAnnotation should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
