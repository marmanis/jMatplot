package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;

/**
 * Artist for displaying contour lines and filled contours on an unstructured triangular grid.
 */
public class TriContourArtist extends Artist {
    private final double[] x;
    private final double[] y;
    private final double[] z;
    private final int[][] triangles;
    private final double[] levels;
    private final boolean filled;
    private Colormap colormap = Colormap.viridis();
    private Color singleColor = null;
    private float lineWidth = 1.5f;

    public TriContourArtist(double[] x, double[] y, double[] z, int[][] triangles, double[] levels, boolean filled) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.triangles = triangles;
        this.levels = levels;
        this.filled = filled;
    }

    public void setColormap(Colormap cmap) { this.colormap = cmap; }
    public void setColor(Color c) { this.singleColor = c; }

    @Override
    public void draw(Backend backend) {
        if (!isVisible()) return;

        double zMin = Double.POSITIVE_INFINITY;
        double zMax = Double.NEGATIVE_INFINITY;
        for (double val : z) {
            if (val < zMin) zMin = val;
            if (val > zMax) zMax = val;
        }

        if (filled) {
            // Draw filled triangles colored by their average z value
            for (int[] tri : triangles) {
                double zAvg = (z[tri[0]] + z[tri[1]] + z[tri[2]]) / 3.0;
                Color faceColor = getLevelColor(zAvg, zMin, zMax);
                
                Path2D.Double path = new Path2D.Double();
                path.moveTo(x[tri[0]], y[tri[0]]);
                path.lineTo(x[tri[1]], y[tri[1]]);
                path.lineTo(x[tri[2]], y[tri[2]]);
                path.closePath();
                
                backend.drawPath(path, null, faceColor, 0);
            }
        } else {
            // Draw contour lines for each level L
            for (double L : levels) {
                double range = levels[levels.length - 1] - levels[0];
                double norm = (range > 0) ? (L - levels[0]) / range : 0.5;
                Color lineColor = (singleColor != null) ? singleColor : colormap.getColor(norm);

                for (int[] tri : triangles) {
                    double x0 = x[tri[0]], y0 = y[tri[0]], z0 = z[tri[0]];
                    double x1 = x[tri[1]], y1 = y[tri[1]], z1 = z[tri[1]];
                    double x2 = x[tri[2]], y2 = y[tri[2]], z2 = z[tri[2]];

                    // Find edges that cross L
                    List<double[]> pts = new ArrayList<>();
                    checkAndAddIntersection(pts, x0, y0, z0, x1, y1, z1, L);
                    checkAndAddIntersection(pts, x1, y1, z1, x2, y2, z2, L);
                    checkAndAddIntersection(pts, x2, y2, z2, x0, y0, z0, L);

                    if (pts.size() >= 2) {
                        backend.drawLine(pts.get(0)[0], pts.get(0)[1], pts.get(1)[0], pts.get(1)[1],
                                         lineColor, lineWidth, null, 1, 1);
                    }
                }
            }
        }
    }

    private void checkAndAddIntersection(List<double[]> pts, double xa, double ya, double za, double xb, double yb, double zb, double L) {
        if ((za >= L && zb < L) || (zb >= L && za < L)) {
            if (za != zb) {
                double t = (L - za) / (zb - za);
                double xi = xa + t * (xb - xa);
                double yi = ya + t * (yb - ya);
                pts.add(new double[]{xi, yi});
            }
        }
    }

    private Color getLevelColor(double val, double zMin, double zMax) {
        if (levels == null || levels.length < 2) {
            double norm = (zMax > zMin) ? (val - zMin) / (zMax - zMin) : 0.5;
            return colormap.getColor(norm);
        }
        if (val < levels[0]) {
            return colormap.getColor(0.0);
        }
        if (val >= levels[levels.length - 1]) {
            return colormap.getColor(1.0);
        }
        for (int k = 0; k < levels.length - 1; k++) {
            if (val >= levels[k] && val < levels[k+1]) {
                double norm = (double) k / (levels.length - 1);
                return colormap.getColor(norm);
            }
        }
        return colormap.getColor(0.5);
    }
}
