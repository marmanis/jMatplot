package org.marmanis.jMatplot.core;

import org.marmanis.jMatplot.backend.Backend;

/**
 * Base class for a 3D primitive projected onto the 2D screen space.
 * Holds a depth value for sorting using the Painter's Algorithm.
 */
public abstract class Primitive3D {
    public final double depth;

    public Primitive3D(double depth) {
        this.depth = depth;
    }

    /**
     * Draw this primitive on the screen using the backend.
     * All coordinates are already in screen coordinates.
     */
    public abstract void draw(Backend backend);
}
