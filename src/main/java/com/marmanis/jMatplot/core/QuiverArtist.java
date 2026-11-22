package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import com.marmanis.jMatplot.backend.SwingBackend;
import java.awt.Color;

/**
 * Artist for displaying vector fields using quivers.
 */
public class QuiverArtist extends Artist {
    private final double[][] X, Y;
    private double[][] U, V;
    private double[][] C;
    private Colormap colormap = Colormap.viridis();
    private Color singleColor = Color.BLACK;
    private float lineWidth = 1.2f;
    private String pivot = "tail"; // "tail", "mid", "tip"

    // Presentation-only transformations. displayScale multiplies each arrow's
    // length in draw() (does NOT mutate U/V). displayStride > 1 skips arrows so
    // fewer are shown; 0/1 = show every one. Defaults leave rendering unchanged.
    private double displayScale = 1.0;
    private int    displayStride = 1;

    public QuiverArtist(double[][] X, double[][] Y, double[][] U, double[][] V) {
        this.X = X;
        this.Y = Y;
        this.U = U;
        this.V = V;
    }

    public QuiverArtist(double[][] X, double[][] Y, double[][] U, double[][] V, double[][] C) {
        this.X = X;
        this.Y = Y;
        this.U = U;
        this.V = V;
        this.C = C;
    }

    public void setColor(Color color) {
        this.singleColor = color;
        this.C = null; // override mapping
    }

    /** @return the arrow-base x grid (rows x cols). */
    public double[][] getX() { return X; }

    /** @return the arrow-base y grid (rows x cols). */
    public double[][] getY() { return Y; }

    /** @return the x-component grid of the vectors (rows x cols). */
    public double[][] getU() { return U; }

    /** @return the y-component grid of the vectors (rows x cols). */
    public double[][] getV() { return V; }

    /**
     * Replace the vector components in place — the basis for animating a vector
     * field: keep a reference to this artist and call {@code setUV} each frame,
     * then repaint. Mirrors {@link ImageArtist#setData} for heatmaps.
     *
     * @param u new x-components (same shape as the grid)
     * @param v new y-components
     */
    public void setUV(double[][] u, double[][] v) {
        this.U = u;
        this.V = v;
    }

    /** @param c new per-arrow scalar colour data (or {@code null} for a single colour). */
    public void setC(double[][] c) {
        this.C = c;
    }

    public void setColormap(Colormap colormap) {
        this.colormap = colormap;
    }

    public void setLineWidth(float width) {
        this.lineWidth = width;
    }

    public void setPivot(String pivot) {
        this.pivot = pivot;
    }

    /**
     * Set a presentation-only length multiplier for each arrow. {@code s > 1}
     * makes arrows longer, {@code s < 1} shorter. Does not mutate U/V.
     *
     * @param s the display scale (must be positive; 1.0 = as-published)
     */
    public void setDisplayScale(double s) {
        this.displayScale = (s > 0) ? s : 1.0;
    }

    /** @return the current arrow-length display scale (1.0 = as-published). */
    public double getDisplayScale() {
        return displayScale;
    }

    /**
     * Show only every {@code stride}-th arrow along each axis. {@code stride = 1}
     * (or 0) shows every arrow; {@code stride = 2} halves the density, etc.
     * A convenience helper for the app's "displayed arrows per dimension" knob.
     */
    public void setDisplayStride(int stride) {
        this.displayStride = Math.max(1, stride);
    }

    /** @return the current arrow-skip stride (1 = every arrow). */
    public int getDisplayStride() {
        return displayStride;
    }

    @Override
    public void draw(Backend backend) {
        if (!isVisible()) return;

        double cMin = Double.POSITIVE_INFINITY;
        double cMax = Double.NEGATIVE_INFINITY;
        if (C != null) {
            for (double[] row : C) {
                for (double val : row) {
                    if (val < cMin) cMin = val;
                    if (val > cMax) cMax = val;
                }
            }
        }

        SwingBackend sb = (backend instanceof SwingBackend) ? (SwingBackend) backend : null;

        int step = Math.max(1, displayStride);
        for (int i = 0; i < X.length; i += step) {
            for (int j = 0; j < X[0].length; j += step) {
                double x = X[i][j];
                double y = Y[i][j];
                double u = U[i][j] * displayScale;
                double v = V[i][j] * displayScale;

                double x1, y1, x2, y2;
                if ("mid".equals(pivot)) {
                    x1 = x - u / 2.0;
                    y1 = y - v / 2.0;
                    x2 = x + u / 2.0;
                    y2 = y + v / 2.0;
                } else if ("tip".equals(pivot)) {
                    x1 = x - u;
                    y1 = y - v;
                    x2 = x;
                    y2 = y;
                } else { // "tail"
                    x1 = x;
                    y1 = y;
                    x2 = x + u;
                    y2 = y + v;
                }

                Color color = singleColor;
                if (C != null) {
                    double norm = (cMax > cMin) ? (C[i][j] - cMin) / (cMax - cMin) : 0.5;
                    color = colormap.getColor(norm);
                }

                drawScreenArrow(backend, sb, x1, y1, x2, y2, color, lineWidth);
            }
        }
    }

    private void drawScreenArrow(Backend backend, SwingBackend sb, double x1, double y1, double x2, double y2, Color color, float lw) {
        double sx1, sy1, sx2, sy2;
        if (sb != null) {
            sx1 = sb.transformX(x1);
            sy1 = sb.transformY(y1);
            sx2 = sb.transformX(x2);
            sy2 = sb.transformY(y2);
        } else {
            backend.drawLine(x1, y1, x2, y2, color, lw, null, 1, 1);
            return;
        }

        // Shaft
        backend.drawScreenLine(sx1, sy1, sx2, sy2, color, lw);

        // Arrow head in screen space
        double dx = sx2 - sx1;
        double dy = sy2 - sy1;
        double len = Math.sqrt(dx*dx + dy*dy);
        if (len < 1e-9) return;

        double headSize = Math.max(4.0, Math.min(10.0, len * 0.25));
        double theta = Math.atan2(dy, dx);
        double angle = Math.toRadians(20);

        double xL = sx2 - headSize * Math.cos(theta - angle);
        double yL = sy2 - headSize * Math.sin(theta - angle);
        double xR = sx2 - headSize * Math.cos(theta + angle);
        double yR = sy2 - headSize * Math.sin(theta + angle);

        backend.drawScreenLine(sx2, sy2, xL, yL, color, lw);
        backend.drawScreenLine(sx2, sy2, xR, yR, color, lw);
    }
}
