package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import com.marmanis.jMatplot.backend.SwingBackend;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Artist for rendering streamlines of a 2D vector field.
 */
public class StreamplotArtist extends Artist {
    private final double[] x;
    private final double[] y;
    private final double[][] U;
    private final double[][] V;

    private double[][] C; // custom color-mapping grid
    private double[][] W; // custom linewidth grid
    private double[][] startPoints; // seed points
    private Colormap colormap = Colormap.viridis();
    private Color singleColor = null;
    private float lineWidth = 1.5f;
    private boolean useSpeedColor = true;
    private double densityX = 1.0;
    private double densityY = 1.0;
    private int numArrows = 1;
    private boolean brokenStreamlines = true;
    private double stepSizeScale = 1.0;

    public StreamplotArtist(double[] x, double[] y, double[][] U, double[][] V) {
        this.x = x;
        this.y = y;
        this.U = U;
        this.V = V;
    }

    public void setColormap(Colormap colormap) {
        this.colormap = colormap;
        this.useSpeedColor = true;
        this.singleColor = null;
    }

    public void setColor(Color color) {
        this.singleColor = color;
        this.useSpeedColor = false;
    }

    public void setColorGrid(double[][] C) {
        this.C = C;
        this.useSpeedColor = true;
        this.singleColor = null;
    }

    public void setLineWidths(double[][] W) {
        this.W = W;
    }

    public void setLineWidth(float width) {
        this.lineWidth = width;
    }

    public void setDensity(double dx, double dy) {
        this.densityX = dx;
        this.densityY = dy;
    }

    public void setNumArrows(int numArrows) {
        this.numArrows = numArrows;
    }

    public void setBrokenStreamlines(boolean broken) {
        this.brokenStreamlines = broken;
    }

    public void setStepSizeScale(double stepSizeScale) {
        this.stepSizeScale = stepSizeScale;
    }

    public void setStartPoints(double[][] startPoints) {
        this.startPoints = startPoints;
    }

    @Override
    public void draw(Backend backend) {
        if (!isVisible()) return;

        double xMin = x[0], xMax = x[x.length - 1];
        double yMin = y[0], yMax = y[y.length - 1];
        double dx = xMax - xMin;
        double dy = yMax - yMin;

        // Calculate global C min/max for colormap normalization
        double cMin = Double.POSITIVE_INFINITY;
        double cMax = Double.NEGATIVE_INFINITY;
        double[][] colorGrid = (C != null) ? C : computeSpeedGrid();
        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                double val = colorGrid[i][j];
                if (Double.isNaN(val)) continue;
                if (val < cMin) cMin = val;
                if (val > cMax) cMax = val;
            }
        }
        if (Math.abs(cMax - cMin) < 1e-9) {
            cMax = cMin + 1.0;
        }

        // Initialize density occupancy grid
        int gridM = (int) (30 * densityY);
        int gridN = (int) (30 * densityX);
        if (gridM < 10) gridM = 10;
        if (gridN < 10) gridN = 10;
        boolean[][] occupied = new boolean[gridM][gridN];

        // Generate seeds
        List<double[]> seeds = new ArrayList<>();
        if (startPoints != null) {
            for (double[] pt : startPoints) {
                seeds.add(pt);
            }
        } else {
            int seedRows = (int) (15 * densityY);
            int seedCols = (int) (15 * densityX);
            if (seedRows < 5) seedRows = 5;
            if (seedCols < 5) seedCols = 5;
            for (int r = 0; r < seedRows; r++) {
                for (int c = 0; c < seedCols; c++) {
                    double sx = xMin + (c + 0.5) * (dx / seedCols);
                    double sy = yMin + (r + 0.5) * (dy / seedRows);
                    seeds.add(new double[]{sx, sy});
                }
            }
        }

        SwingBackend sb = (backend instanceof SwingBackend) ? (SwingBackend) backend : null;
        double stepSize = Math.min(dx, dy) * 0.015 * stepSizeScale;

        for (double[] seed : seeds) {
            double sx = seed[0];
            double sy = seed[1];

            int sCol = (int) ((sx - xMin) / dx * gridN);
            int sRow = (int) ((sy - yMin) / dy * gridM);
            if (sCol >= 0 && sCol < gridN && sRow >= 0 && sRow < gridM) {
                if (occupied[sRow][sCol]) continue;
            }

            List<double[]> streamline = new ArrayList<>();
            streamline.add(new double[]{sx, sy});

            // Integrate forward
            double px = sx;
            double py = sy;
            for (int step = 0; step < 120; step++) {
                double[] vel = interpolateUV(px, py);
                if (vel == null) break;
                double u = vel[0];
                double v = vel[1];
                double speed = Math.sqrt(u*u + v*v);
                if (speed < 1e-4) break;

                px += (u / speed) * stepSize;
                py += (v / speed) * stepSize;

                int col = (int) ((px - xMin) / dx * gridN);
                int row = (int) ((py - yMin) / dy * gridM);
                if (col < 0 || col >= gridN || row < 0 || row >= gridM) break;
                if (brokenStreamlines && occupied[row][col]) break;

                occupied[row][col] = true;
                streamline.add(new double[]{px, py});
            }

            // Integrate backward
            px = sx;
            py = sy;
            for (int step = 0; step < 120; step++) {
                double[] vel = interpolateUV(px, py);
                if (vel == null) break;
                double u = vel[0];
                double v = vel[1];
                double speed = Math.sqrt(u*u + v*v);
                if (speed < 1e-4) break;

                px -= (u / speed) * stepSize;
                py -= (v / speed) * stepSize;

                int col = (int) ((px - xMin) / dx * gridN);
                int row = (int) ((py - yMin) / dy * gridM);
                if (col < 0 || col >= gridN || row < 0 || row >= gridM) break;
                if (brokenStreamlines && occupied[row][col]) break;

                occupied[row][col] = true;
                streamline.add(0, new double[]{px, py});
            }

            // Render streamline
            if (streamline.size() >= 2) {
                for (int idx = 0; idx < streamline.size() - 1; idx++) {
                    double[] p1 = streamline.get(idx);
                    double[] p2 = streamline.get(idx + 1);

                    Color color = singleColor != null ? singleColor : Color.BLACK;
                    if (useSpeedColor) {
                        double midX = (p1[0] + p2[0]) / 2.0;
                        double midY = (p1[1] + p2[1]) / 2.0;
                        double[] midC = interpolate(colorGrid, midX, midY);
                        if (midC != null) {
                            double norm = (midC[0] - cMin) / (cMax - cMin);
                            if (norm < 0) norm = 0;
                            if (norm > 1) norm = 1;
                            color = colormap.getColor(norm);
                        }
                    }

                    float segmentLw = this.lineWidth;
                    if (W != null) {
                        double midX = (p1[0] + p2[0]) / 2.0;
                        double midY = (p1[1] + p2[1]) / 2.0;
                        double[] midW = interpolate(W, midX, midY);
                        if (midW != null) {
                            segmentLw = (float) midW[0];
                        }
                    }

                    backend.drawLine(p1[0], p1[1], p2[0], p2[1], color, segmentLw, null, 1, 1);
                }

                // Draw arrows along streamline
                if (numArrows > 0) {
                    int segments = streamline.size() - 1;
                    for (int arrowIdx = 1; arrowIdx <= numArrows; arrowIdx++) {
                        int targetSeg = segments * arrowIdx / (numArrows + 1);
                        if (targetSeg >= 0 && targetSeg < segments) {
                            double[] p1 = streamline.get(targetSeg);
                            double[] p2 = streamline.get(targetSeg + 1);

                            Color arrColor = singleColor != null ? singleColor : Color.BLACK;
                            if (useSpeedColor) {
                                double midX = (p1[0] + p2[0]) / 2.0;
                                double midY = (p1[1] + p2[1]) / 2.0;
                                double[] midC = interpolate(colorGrid, midX, midY);
                                if (midC != null) {
                                    double norm = (midC[0] - cMin) / (cMax - cMin);
                                    if (norm < 0) norm = 0;
                                    if (norm > 1) norm = 1;
                                    arrColor = colormap.getColor(norm);
                                }
                            }

                            float segmentLw = this.lineWidth;
                            if (W != null) {
                                double midX = (p1[0] + p2[0]) / 2.0;
                                double midY = (p1[1] + p2[1]) / 2.0;
                                double[] midW = interpolate(W, midX, midY);
                                if (midW != null) {
                                    segmentLw = (float) midW[0];
                                }
                            }

                            drawScreenArrow(backend, sb, p1[0], p1[1], p2[0], p2[1], arrColor, segmentLw);
                        }
                    }
                }
            }
        }
    }

    private double[] interpolate(double[][] grid, double px, double py) {
        int nx = x.length;
        int ny = y.length;
        if (px < x[0] || px > x[nx - 1] || py < y[0] || py > y[ny - 1]) {
            return null;
        }

        int i = 0;
        while (i < nx - 2 && px > x[i + 1]) i++;
        int j = 0;
        while (j < ny - 2 && py > y[j + 1]) j++;

        double x0 = x[i], x1 = x[i + 1];
        double y0 = y[j], y1 = y[j + 1];

        double tx = (px - x0) / (x1 - x0);
        double ty = (py - y0) / (y1 - y0);

        double v00 = grid[j][i];
        double v10 = grid[j][i + 1];
        double v01 = grid[j + 1][i];
        double v11 = grid[j + 1][i + 1];

        if (Double.isNaN(v00) || Double.isNaN(v10) || Double.isNaN(v01) || Double.isNaN(v11)) {
            return null;
        }

        double val = (1 - tx) * (1 - ty) * v00 + tx * (1 - ty) * v10 + (1 - tx) * ty * v01 + tx * ty * v11;
        return new double[]{val};
    }

    private double[] interpolateUV(double px, double py) {
        double[] uVal = interpolate(U, px, py);
        double[] vVal = interpolate(V, px, py);
        if (uVal == null || vVal == null) return null;
        return new double[]{uVal[0], vVal[0]};
    }

    private double[][] computeSpeedGrid() {
        double[][] speed = new double[y.length][x.length];
        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                speed[i][j] = Math.sqrt(U[i][j]*U[i][j] + V[i][j]*V[i][j]);
            }
        }
        return speed;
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

        double dx = sx2 - sx1;
        double dy = sy2 - sy1;
        double len = Math.sqrt(dx*dx + dy*dy);
        if (len < 1e-9) return;

        double headSize = Math.max(4.0, Math.min(10.0, len * 0.35));
        double theta = Math.atan2(dy, dx);
        double angle = Math.toRadians(25);

        double xL = sx2 - headSize * Math.cos(theta - angle);
        double yL = sy2 - headSize * Math.sin(theta - angle);
        double xR = sx2 - headSize * Math.cos(theta + angle);
        double yR = sy2 - headSize * Math.sin(theta + angle);

        backend.drawScreenLine(sx2, sy2, xL, yL, color, lw);
        backend.drawScreenLine(sx2, sy2, xR, yR, color, lw);
    }
}
