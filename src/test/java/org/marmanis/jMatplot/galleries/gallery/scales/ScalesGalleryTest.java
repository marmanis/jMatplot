package org.marmanis.jMatplot.galleries.gallery.scales;

import org.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.scales gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class ScalesGalleryTest {

    /** Verify ScalesOverview creates a valid Figure. */
    @Test
    public void testScalesOverview() {
        Figure fig = new ScalesOverview().create();
        assertNotNull(fig, "ScalesOverview.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ScalesOverview should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify LogitScale creates a valid Figure. */
    @Test
    public void testLogitScale() {
        Figure fig = new LogitScale().create();
        assertNotNull(fig, "LogitScale.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "LogitScale should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify SymlogDemo creates a valid Figure. */
    @Test
    public void testSymlogDemo() {
        Figure fig = new SymlogDemo().create();
        assertNotNull(fig, "SymlogDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "SymlogDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

}
