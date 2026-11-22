package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.util.List;

/**
 * Interface implemented by all 3D-capable Artists in jMatplot.
 * Allows the 3D axes to collect, project, and depth-sort their primitives.
 */
public interface Artist3D {
    /**
     * Collect and project all 3D shapes from this artist into the primitives list.
     *
     * @param ax      the parent 3D axes
     * @param backend the rendering backend containing the current viewport
     * @param list    the list to add the projected primitives to
     */
    void collectPrimitives(Axes3D ax, Backend backend, List<Primitive3D> list);
}
