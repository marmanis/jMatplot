package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.awt.geom.Path2D;

/**
 * Artist for displaying contour lines and filled contours.
 */
public class ContourArtist extends Artist {
    private final double[][] Z;
    private final double[] levels;
    private final boolean filled;
    
    private double[] x;
    private double[] y;
    private double[][] X;
    private double[][] Y;

    private Colormap colormap = Colormap.viridis();
    private Color singleColor = null;
    private float lineWidth = 1.5f;

    private boolean showLabels = false;
    private int labelFontSize = 9;

    public ContourArtist(double[][] Z, double[] levels, boolean filled) {
        this.Z = Z;
        this.levels = levels;
        this.filled = filled;
    }

    public ContourArtist(double[] x, double[] y, double[][] Z, double[] levels, boolean filled) {
        this.x = x;
        this.y = y;
        this.Z = Z;
        this.levels = levels;
        this.filled = filled;
    }

    public ContourArtist(double[][] X, double[][] Y, double[][] Z, double[] levels, boolean filled) {
        this.X = X;
        this.Y = Y;
        this.Z = Z;
        this.levels = levels;
        this.filled = filled;
    }

    public void setColormap(Colormap cmap) { this.colormap = cmap; }
    public void setColor(Color color) { this.singleColor = color; }
    public void setLineWidth(float width) { this.lineWidth = width; }

    public void clabel(boolean inline, int fontSize) {
        this.showLabels = true;
        this.labelFontSize = fontSize;
    }

    private double getXValue(int i, int j) {
        if (X != null) return X[i][j];
        if (x != null) return x[j];
        return j;
    }

    private double getYValue(int i, int j) {
        if (Y != null) return Y[i][j];
        if (y != null) return y[i];
        return i;
    }

    @Override
    public void draw(Backend backend) {
        if (!isVisible()) return;

        double zMin = Double.POSITIVE_INFINITY;
        double zMax = Double.NEGATIVE_INFINITY;
        for (double[] row : Z) {
            for (double val : row) {
                if (val < zMin) zMin = val;
                if (val > zMax) zMax = val;
            }
        }

        if (filled) {
            // Draw filled cell bands
            for (int i = 0; i < Z.length - 1; i++) {
                for (int j = 0; j < Z[0].length - 1; j++) {
                    double x0 = getXValue(i, j),     y0 = getYValue(i, j),     v0 = Z[i][j];
                    double x1 = getXValue(i, j + 1), y1 = getYValue(i, j + 1), v1 = Z[i][j + 1];
                    double x2 = getXValue(i + 1, j + 1), y2 = getYValue(i + 1, j + 1), v2 = Z[i + 1][j + 1];
                    double x3 = getXValue(i + 1, j), y3 = getYValue(i + 1, j), v3 = Z[i + 1][j];

                    double xMid = (x0 + x1 + x2 + x3) / 4.0;
                    double yMid = (y0 + y1 + y2 + y3) / 4.0;
                    double vMid = (v0 + v1 + v2 + v3) / 4.0;

                    // Triangle 0
                    Color c0 = getLevelColor((v0 + v1 + vMid) / 3.0, zMin, zMax);
                    drawFilledTriangle(backend, x0, y0, x1, y1, xMid, yMid, c0);

                    // Triangle 1
                    Color c1 = getLevelColor((v1 + v2 + vMid) / 3.0, zMin, zMax);
                    drawFilledTriangle(backend, x1, y1, x2, y2, xMid, yMid, c1);

                    // Triangle 2
                    Color c2 = getLevelColor((v2 + v3 + vMid) / 3.0, zMin, zMax);
                    drawFilledTriangle(backend, x2, y2, x3, y3, xMid, yMid, c2);

                    // Triangle 3
                    Color c3 = getLevelColor((v3 + v0 + vMid) / 3.0, zMin, zMax);
                    drawFilledTriangle(backend, x3, y3, x0, y0, xMid, yMid, c3);
                }
            }
        } else {
            // Marching Squares for contour lines
            int labelCounter = 0;
            for (double L : levels) {
                double range = levels[levels.length - 1] - levels[0];
                double norm = (range > 0) ? (L - levels[0]) / range : 0.5;
                Color lineColor = (singleColor != null) ? singleColor : colormap.getColor(norm);

                for (int i = 0; i < Z.length - 1; i++) {
                    for (int j = 0; j < Z[0].length - 1; j++) {
                        double x0 = getXValue(i, j),     y0 = getYValue(i, j),     v0 = Z[i][j];
                        double x1 = getXValue(i, j + 1), y1 = getYValue(i, j + 1), v1 = Z[i][j + 1];
                        double x2 = getXValue(i + 1, j + 1), y2 = getYValue(i + 1, j + 1), v2 = Z[i + 1][j + 1];
                        double x3 = getXValue(i + 1, j), y3 = getYValue(i + 1, j), v3 = Z[i + 1][j];

                        int state = 0;
                        if (v0 >= L) state |= 1;
                        if (v1 >= L) state |= 2;
                        if (v2 >= L) state |= 4;
                        if (v3 >= L) state |= 8;

                        double xP0 = 0, yP0 = 0, xP1 = 0, yP1 = 0, xP2 = 0, yP2 = 0, xP3 = 0, yP3 = 0;
                        if (((v0 >= L) != (v1 >= L))) {
                            double t = (L - v0) / (v1 - v0);
                            xP0 = x0 + t * (x1 - x0);
                            yP0 = y0 + t * (y1 - y0);
                        }
                        if (((v1 >= L) != (v2 >= L))) {
                            double t = (L - v1) / (v2 - v1);
                            xP1 = x1 + t * (x2 - x1);
                            yP1 = y1 + t * (y2 - y1);
                        }
                        if (((v2 >= L) != (v3 >= L))) {
                            double t = (L - v2) / (v3 - v2);
                            xP2 = x2 + t * (x3 - x2);
                            yP2 = y2 + t * (y3 - y2);
                        }
                        if (((v3 >= L) != (v0 >= L))) {
                            double t = (L - v3) / (v0 - v3);
                            xP3 = x3 + t * (x0 - x3);
                            yP3 = y3 + t * (y0 - y3);
                        }

                        double midX = 0, midY = 0;
                        boolean segmentsDrawn = false;

                        switch (state) {
                            case 1:  // 0001
                            case 14: // 1110
                                drawSegment(backend, xP3, yP3, xP0, yP0, lineColor);
                                midX = (xP3 + xP0) / 2.0;
                                midY = (yP3 + yP0) / 2.0;
                                segmentsDrawn = true;
                                break;
                            case 2:  // 0010
                            case 13: // 1101
                                drawSegment(backend, xP0, yP0, xP1, yP1, lineColor);
                                midX = (xP0 + xP1) / 2.0;
                                midY = (yP0 + yP1) / 2.0;
                                segmentsDrawn = true;
                                break;
                            case 3:  // 0011
                            case 12: // 1100
                                drawSegment(backend, xP3, yP3, xP1, yP1, lineColor);
                                midX = (xP3 + xP1) / 2.0;
                                midY = (yP3 + yP1) / 2.0;
                                segmentsDrawn = true;
                                break;
                            case 4:  // 0100
                            case 11: // 1011
                                drawSegment(backend, xP1, yP1, xP2, yP2, lineColor);
                                midX = (xP1 + xP2) / 2.0;
                                midY = (yP1 + yP2) / 2.0;
                                segmentsDrawn = true;
                                break;
                            case 5:  // 0101
                            case 10: // 1010 (saddle points)
                                double avg = (v0 + v1 + v2 + v3) / 4.0;
                                if (avg >= L) {
                                    drawSegment(backend, xP0, yP0, xP3, yP3, lineColor);
                                    drawSegment(backend, xP1, yP1, xP2, yP2, lineColor);
                                    midX = (xP0 + xP3 + xP1 + xP2) / 4.0;
                                    midY = (yP0 + yP3 + yP1 + yP2) / 4.0;
                                } else {
                                    drawSegment(backend, xP0, yP0, xP1, yP1, lineColor);
                                    drawSegment(backend, xP3, yP3, xP2, yP2, lineColor);
                                    midX = (xP0 + xP1 + xP3 + xP2) / 4.0;
                                    midY = (yP0 + yP1 + yP3 + yP2) / 4.0;
                                }
                                segmentsDrawn = true;
                                break;
                            case 6:  // 0110
                            case 9:  // 1001
                                drawSegment(backend, xP0, yP0, xP2, yP2, lineColor);
                                midX = (xP0 + xP2) / 2.0;
                                midY = (yP0 + yP2) / 2.0;
                                segmentsDrawn = true;
                                break;
                            case 7:  // 0111
                            case 8:  // 1000
                                drawSegment(backend, xP3, yP3, xP2, yP2, lineColor);
                                midX = (xP3 + xP2) / 2.0;
                                midY = (yP3 + yP2) / 2.0;
                                segmentsDrawn = true;
                                break;
                        }

                        if (segmentsDrawn && showLabels) {
                            labelCounter++;
                            // draw label every 35 segments to avoid overlap
                            if (labelCounter % 35 == 1) {
                                String labelText;
                                if (L == (int) L) {
                                    labelText = String.format("%d", (int) L);
                                } else {
                                    labelText = String.format("%.1f", L);
                                }
                                backend.drawText(labelText, midX, midY, lineColor, "SansSerif", labelFontSize);
                            }
                        }
                    }
                }
            }
        }
    }

    private void drawSegment(Backend backend, double xA, double yA, double xB, double yB, Color c) {
        backend.drawLine(xA, yA, xB, yB, c, lineWidth, null, 1, 1);
    }

    private void drawFilledTriangle(Backend backend, double xa, double ya, double xb, double yb, double xc, double yc, Color c) {
        Path2D.Double path = new Path2D.Double();
        path.moveTo(xa, ya);
        path.lineTo(xb, yb);
        path.lineTo(xc, yc);
        path.closePath();
        backend.drawPath(path, null, c, 0);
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
