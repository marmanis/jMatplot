package org.marmanis.jMatplot.core;

import org.marmanis.jMatplot.backend.Backend;
import java.awt.Color;

/**
 * An artist that draws data points with vertical error bars and optional caps.
 */
public class Errorbar extends Artist {
    private final double[] x;
    private final double[] y;
    private final double[] yerr;
    private float capsize = 5.0f;
    private String fmt = "o";
    private Color color = Color.BLUE;
    private float lineWidth = 1.0f;

    public Errorbar(double[] x, double[] y, double[] yerr) {
        this.x = x;
        this.y = y;
        this.yerr = yerr;
    }

    @Override
    public void draw(Backend backend) {
        if (!isVisible() || x.length == 0) return;

        for (int i = 0; i < x.length; i++) {
            double xi = x[i];
            double yi = y[i];
            double err = (yerr != null && i < yerr.length) ? yerr[i] : 0.0;

            double sx = backend.transformX(xi);
            double sy = backend.transformY(yi);

            // Skip drawing this point if center is masked
            if (sx == -999999.0 || sy == -999999.0) continue;

            // Draw vertical error line
            if (err > 0) {
                double yLow = yi - err;
                double yHigh = yi + err;

                double syLow = backend.transformY(yLow);
                double syHigh = backend.transformY(yHigh);

                // Draw lower error segment if not masked
                if (syLow != -999999.0) {
                    backend.drawScreenLine(sx, sy, sx, syLow, color, lineWidth);
                    if (capsize > 0) {
                        backend.drawScreenLine(sx - capsize, syLow, sx + capsize, syLow, color, lineWidth);
                    }
                }

                // Draw upper error segment if not masked
                if (syHigh != -999999.0) {
                    backend.drawScreenLine(sx, sy, sx, syHigh, color, lineWidth);
                    if (capsize > 0) {
                        backend.drawScreenLine(sx - capsize, syHigh, sx + capsize, syHigh, color, lineWidth);
                    }
                }
            }

            // Draw marker
            if (fmt != null && !fmt.isEmpty()) {
                backend.drawScreenMarker(sx, sy, fmt, 6.0f, color);
            }
        }
    }

    public float getCapsize() { return capsize; }
    public void setCapsize(float capsize) { this.capsize = capsize; }

    public String getFmt() { return fmt; }
    public void setFmt(String fmt) { this.fmt = fmt; }

    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }

    public float getLineWidth() { return lineWidth; }
    public void setLineWidth(float lineWidth) { this.lineWidth = lineWidth; }
}
