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

        backend.drawImage(data, colormap, normalize, x0, x1, y0, y1);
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
