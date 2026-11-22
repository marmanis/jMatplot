package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;

/**
 * Artist for displaying 2D images.
 */
public class ImageArtist extends Artist {
    private double[][] data;
    private Colormap colormap;
    private Normalize normalize;

    // Data-coordinate bounds the image is mapped onto (matplotlib's imshow
    // `extent = [left, right, bottom, top]`). Defaults to the pixel-index box
    // [0, cols] x [0, rows]. Because the image is drawn through the axes' data
    // -> screen transform, it now scales with zoom/pan like every other artist.
    private double x0, x1, y0, y1;

    // Presentation-only intensity multiplier: values are scaled by this factor
    // before the {@link Normalize} maps them to the colormap. > 1 makes pixels
    // look more intense (they saturate sooner), < 1 makes them look fainter.
    // Default 1.0 leaves rendering identical to the untransformed data.
    private double displayScale = 1.0;

    public ImageArtist(double[][] data, Colormap colormap, Normalize normalize) {
        this.data = data;
        this.colormap = colormap;
        this.normalize = normalize;
        this.x0 = 0;
        this.x1 = (data.length > 0) ? data[0].length : 0;
        this.y0 = 0;
        this.y1 = data.length;
    }

    /**
     * Set the data-coordinate rectangle the image is mapped onto.
     *
     * @param x0 left edge (data x), x1 right edge, y0 bottom edge (data y), y1 top edge
     */
    public void setExtent(double x0, double x1, double y0, double y1) {
        this.x0 = x0;
        this.x1 = x1;
        this.y0 = y0;
        this.y1 = y1;
    }

    /** @return the image extent as {@code [left, right, bottom, top]}. */
    public double[] getExtent() {
        return new double[]{x0, x1, y0, y1};
    }

    @Override
    public void draw(Backend backend) {
        if (!isVisible()) return;

        Normalize effective = normalize;
        if (displayScale != 1.0) {
            // Multiply each pixel by displayScale before the underlying normalize
            // maps it into [0,1]. No data is mutated; this affects rendering only.
            final Normalize inner = normalize;
            final double s = displayScale;
            effective = new Normalize() {
                @Override
                public double normalize(double v) {
                    return inner.normalize(v * s);
                }
            };
        }
        backend.drawImage(data, colormap, effective, x0, x1, y0, y1);
    }

    /**
     * Set a presentation-only intensity multiplier. Pixels are scaled by
     * {@code s} before being handed to the colormap normalise, so {@code s > 1}
     * makes the heatmap look more intense and {@code s < 1} makes it fainter.
     * Does not mutate the underlying data.
     *
     * @param s the display scale (must be positive; 1.0 = as-published)
     */
    public void setDisplayScale(double s) {
        this.displayScale = (s > 0) ? s : 1.0;
    }

    /** @return the current display-scale multiplier (1.0 = as-published). */
    public double getDisplayScale() {
        return displayScale;
    }

    /**
     * Replace the image data in place — the basis for animating a heatmap: keep
     * a reference to this artist and call {@code setData} each frame, then repaint
     * the enclosing panel. Mirrors {@link Line2D#setYData} for line animations.
     *
     * @param data the new pixel data
     */
    public void setData(double[][] data) {
        this.data = data;
    }

    /** @return the current image data. */
    public double[][] getData() {
        return data;
    }

    /** @param colormap the colormap to apply. */
    public void setColormap(Colormap colormap) {
        this.colormap = colormap;
    }

    /** @return the colormap in use. */
    public Colormap getColormap() {
        return colormap;
    }

    /** @param normalize the normalisation to apply. */
    public void setNormalize(Normalize normalize) {
        this.normalize = normalize;
    }

    /** @return the normalisation in use. */
    public Normalize getNormalize() {
        return normalize;
    }
}
