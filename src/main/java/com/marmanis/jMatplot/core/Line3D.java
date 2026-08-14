package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.util.List;

/**
 * 3D Line Artist. Draws a series of points connected by segments in 3D space,
 * with optional markers.
 */
public class Line3D extends Artist implements Artist3D {

    private double[] xData;
    private double[] yData;
    private double[] zData;

    private Color color = Color.BLUE;
    private float lineWidth = 1.5f;
    private String marker = null;
    private float markerSize = 6.0f;

    public Line3D(double[] x, double[] y, double[] z, String fmt) {
        this.xData = x;
        this.yData = y;
        this.zData = z;
        parseFormat(fmt);
    }

    public double[] getXData() { return xData; }
    public double[] getYData() { return yData; }
    public double[] getZData() { return zData; }

    public void setXData(double[] xData) { this.xData = xData; }
    public void setYData(double[] yData) { this.yData = yData; }
    public void setZData(double[] zData) { this.zData = zData; }

    public void setColor(Color color) { this.color = color; }
    public void setLineWidth(float width) { this.lineWidth = width; }
    public void setMarker(String marker) { this.marker = marker; }
    public void setMarkerSize(float size) { this.markerSize = size; }

    private void parseFormat(String fmt) {
        if (fmt == null || fmt.isEmpty()) return;
        // Parse simple formats like "r--", "bo", "g-", etc.
        int i = 0;
        while (i < fmt.length()) {
            char c = fmt.charAt(i);
            if (c == 'r') { color = Color.RED; i++; }
            else if (c == 'g') { color = Color.GREEN; i++; }
            else if (c == 'b') { color = Color.BLUE; i++; }
            else if (c == 'c') { color = Color.CYAN; i++; }
            else if (c == 'm') { color = Color.MAGENTA; i++; }
            else if (c == 'y') { color = Color.YELLOW; i++; }
            else if (c == 'k') { color = Color.BLACK; i++; }
            else if (c == 'w') { color = Color.WHITE; i++; }
            else if (c == '-') {
                if (i + 1 < fmt.length() && fmt.charAt(i + 1) == '-') {
                    i += 2;
                } else if (i + 1 < fmt.length() && fmt.charAt(i + 1) == '.') {
                    i += 2;
                } else {
                    i++;
                }
            } else if (c == ':') {
                i++;
            } else if ("osd+x.^v".indexOf(c) >= 0) {
                marker = String.valueOf(c);
                i++;
            } else {
                i++;
            }
        }
    }

    @Override
    public void draw(Backend backend) {
        // Handled by parent Axes3D via collectPrimitives
    }

    @Override
    public void collectPrimitives(Axes3D ax, com.marmanis.jMatplot.backend.Backend backend, List<Primitive3D> list) {
        if (!isVisible() || xData == null || xData.length == 0) return;

        double vx = backend.getVx();
        double vy = backend.getVy();
        double vw = backend.getVw();
        double vh = backend.getVh();

        // Obtain parent limits
        double xlMin = ax.getResolvedXMin();
        double xlMax = ax.getResolvedXMax();
        double ylMin = ax.getResolvedYMin();
        double ylMax = ax.getResolvedYMax();
        double zlMin = ax.getResolvedZMin();
        double zlMax = ax.getResolvedZMax();

        // 1. Collect lines
        if (xData.length >= 2) {
            for (int i = 0; i < xData.length - 1; i++) {
                final double x1 = xData[i];
                final double y1 = yData[i];
                final double z1 = zData[i];
                final double x2 = xData[i + 1];
                final double y2 = yData[i + 1];
                final double z2 = zData[i + 1];

                // Project points
                final Axes3D.Point3D pt1 = ax.project(x1, y1, z1, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                final Axes3D.Point3D pt2 = ax.project(x2, y2, z2, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

                double avgDepth = (pt1.z + pt2.z) / 2.0;

                list.add(new Primitive3D(avgDepth) {
                    @Override
                    public void draw(Backend backend) {
                        backend.drawScreenLine(pt1.x, pt1.y, pt2.x, pt2.y, color, lineWidth);
                    }
                });
            }
        }

        // 2. Collect markers
        if (marker != null) {
            for (int i = 0; i < xData.length; i++) {
                final double mx = xData[i];
                final double my = yData[i];
                final double mz = zData[i];

                final Axes3D.Point3D pt = ax.project(mx, my, mz, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

                list.add(new Primitive3D(pt.z) {
                    @Override
                    public void draw(Backend backend) {
                        backend.drawScreenMarker(pt.x, pt.y, marker, markerSize, color);
                    }
                });
            }
        }
    }
}
