package com.marmanis.jMatplot.galleries.gallery.animation;

import com.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.animation gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class AnimationGalleryTest {

    /** Verify SimpleAnim creates a valid Figure. */
    @Test
    public void testSimpleAnim() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.SimpleAnim().create();
        assertNotNull(fig, "SimpleAnim.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SimpleAnim should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify AnimatingDecay creates a valid Figure. */
    @Test
    public void testAnimatingDecay() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.AnimatingDecay().create();
        assertNotNull(fig, "AnimatingDecay.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "AnimatingDecay should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify BarAnim creates a valid Figure. */
    @Test
    public void testBarAnim() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.BarAnim().create();
        assertNotNull(fig, "BarAnim.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "BarAnim should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify DoubleAnim creates a valid Figure. */
    @Test
    public void testDoubleAnim() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.DoubleAnim().create();
        assertNotNull(fig, "DoubleAnim.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "DoubleAnim should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify DynamicImage creates a valid Figure. */
    @Test
    public void testDynamicImage() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.DynamicImage().create();
        assertNotNull(fig, "DynamicImage.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "DynamicImage should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify RainAnim creates a valid Figure. */
    @Test
    public void testRainAnim() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.RainAnim().create();
        assertNotNull(fig, "RainAnim.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "RainAnim should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SineWave creates a valid Figure. */
    @Test
    public void testSineWave() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.SineWave().create();
        assertNotNull(fig, "SineWave.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SineWave should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify StripChart creates a valid Figure. */
    @Test
    public void testStripChart() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.StripChart().create();
        assertNotNull(fig, "StripChart.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "StripChart should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify WavePropagation creates a valid Figure. */
    @Test
    public void testWavePropagation() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.WavePropagation().create();
        assertNotNull(fig, "WavePropagation.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "WavePropagation should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PondRipple3D creates a valid Figure. */
    @Test
    public void testPondRipple3D() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.PondRipple3D().create();
        assertNotNull(fig, "PondRipple3D.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PondRipple3D should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify HelixAnimation3D creates a valid Figure. */
    @Test
    public void testHelixAnimation3D() {
        Figure fig = new com.marmanis.jMatplot.galleries.gallery.animation.HelixAnimation3D().create();
        assertNotNull(fig, "HelixAnimation3D.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "HelixAnimation3D should have at least one Axes");
        assertNotNull(fig.getTitle());
    }
}
