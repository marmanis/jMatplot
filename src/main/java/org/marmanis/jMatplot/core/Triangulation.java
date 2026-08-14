package org.marmanis.jMatplot.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Computes Delaunay triangulation of a set of 2D points using the Bowyer-Watson algorithm.
 */
public class Triangulation {
    private final double[] x;
    private final double[] y;
    private final int[][] triangles;

    public Triangulation(double[] x, double[] y) {
        this.x = x;
        this.y = y;
        this.triangles = computeDelaunay(x, y);
    }

    public Triangulation(double[] x, double[] y, int[][] triangles) {
        this.x = x;
        this.y = y;
        this.triangles = triangles;
    }

    public double[] getX() { return x; }
    public double[] getY() { return y; }
    public int[][] getTriangles() { return triangles; }

    private int[][] computeDelaunay(double[] x, double[] y) {
        int n = x.length;
        if (n < 3) return new int[0][3];

        // Find bounds
        double xMin = x[0], xMax = x[0], yMin = y[0], yMax = y[0];
        for (int i = 1; i < n; i++) {
            if (x[i] < xMin) xMin = x[i];
            if (x[i] > xMax) xMax = x[i];
            if (y[i] < yMin) yMin = y[i];
            if (y[i] > yMax) yMax = y[i];
        }

        double dx = xMax - xMin;
        double dy = yMax - yMin;
        double deltaMax = Math.max(dx, dy);
        double xMid = (xMin + xMax) / 2.0;
        double yMid = (yMin + yMax) / 2.0;

        // Super-triangle vertices (indices n, n+1, n+2)
        double[] extendedX = new double[n + 3];
        double[] extendedY = new double[n + 3];
        System.arraycopy(x, 0, extendedX, 0, n);
        System.arraycopy(y, 0, extendedY, 0, n);

        extendedX[n]     = xMid - 20 * deltaMax;
        extendedY[n]     = yMid - deltaMax;
        extendedX[n + 1] = xMid;
        extendedY[n + 1] = yMid + 20 * deltaMax;
        extendedX[n + 2] = xMid + 20 * deltaMax;
        extendedY[n + 2] = yMid - deltaMax;

        List<int[]> triangleList = new ArrayList<>();
        triangleList.add(new int[]{n, n + 1, n + 2});

        for (int i = 0; i < n; i++) {
            double px = x[i];
            double py = y[i];

            List<int[]> badTriangles = new ArrayList<>();
            for (int[] tri : triangleList) {
                if (inCircumcircle(px, py, extendedX[tri[0]], extendedY[tri[0]],
                                            extendedX[tri[1]], extendedY[tri[1]],
                                            extendedX[tri[2]], extendedY[tri[2]])) {
                    badTriangles.add(tri);
                }
            }

            List<int[]> polygon = new ArrayList<>();
            for (int[] tri : badTriangles) {
                for (int edge = 0; edge < 3; edge++) {
                    int edgeStart = tri[edge];
                    int edgeEnd   = tri[(edge + 1) % 3];
                    boolean shared = false;
                    for (int[] other : badTriangles) {
                        if (other == tri) continue;
                        boolean hasStart = (other[0] == edgeStart || other[1] == edgeStart || other[2] == edgeStart);
                        boolean hasEnd   = (other[0] == edgeEnd   || other[1] == edgeEnd   || other[2] == edgeEnd);
                        if (hasStart && hasEnd) {
                            shared = true;
                            break;
                        }
                    }
                    if (!shared) {
                        polygon.add(new int[]{edgeStart, edgeEnd});
                    }
                }
            }

            triangleList.removeAll(badTriangles);

            for (int[] edge : polygon) {
                triangleList.add(new int[]{edge[0], edge[1], i});
            }
        }

        // Remove triangles containing super-triangle vertices
        List<int[]> result = new ArrayList<>();
        for (int[] tri : triangleList) {
            if (tri[0] < n && tri[1] < n && tri[2] < n) {
                result.add(tri);
            }
        }

        return result.toArray(new int[0][]);
    }

    private boolean inCircumcircle(double px, double py, double x0, double y0, double x1, double y1, double x2, double y2) {
        double d = 2 * (x0 * (y1 - y2) + x1 * (y2 - y0) + x2 * (y0 - y1));
        if (Math.abs(d) < 1e-9) return false;

        double ux = ((x0 * x0 + y0 * y0) * (y1 - y2) + (x1 * x1 + y1 * y1) * (y2 - y0) + (x2 * x2 + y2 * y2) * (y0 - y1)) / d;
        double uy = ((x0 * x0 + y0 * y0) * (x2 - x1) + (x1 * x1 + y1 * y1) * (x0 - x2) + (x2 * x2 + y2 * y2) * (x1 - x0)) / d;
        double r2 = (x0 - ux) * (x0 - ux) + (y0 - uy) * (y0 - uy);
        double dist2 = (px - ux) * (px - ux) + (py - uy) * (py - uy);

        return dist2 <= r2;
    }
}
