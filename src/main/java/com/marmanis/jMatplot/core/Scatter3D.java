package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.util.List;

/**
 * 3D Scatter Artist. Draws markers in 3D space with optional varying sizes and colors.
 */
public class Scatter3D extends Artist implements Artist3D {

    private double[] xData;
    private double[] yData;
    private double[] zData;

    private Color color = Color.BLUE;
    private Color[] colors = null;
    private float markerSize = 8.0f;
    private float[] markerSizes = null;
    private String marker = "o";

    public Scatter3D(double[] x, double[] y, double[] z) {
        this.xData = x;
        this.yData = y;
        this.zData = z;
    }

    public double[] getXData() { return xData; }
    public double[] getYData() { return yData; }
    public double[] getZData() { return zData; }

    public void setXData(double[] xData) { this.xData = xData; }
    public void setYData(double[] yData) { this.yData = yData; }
    public void setZData(double[] zData) { this.zData = zData; }

    public void setColor(Color color) { this.color = color; }
    public void setColors(Color[] colors) { this.colors = colors; }
    public void setMarkerSize(float size) { this.markerSize = size; }
    public void setMarkerSizes(float[] sizes) { this.markerSizes = sizes; }
    public void setMarker(String marker) { this.marker = marker; }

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

        double xlMin = ax.getResolvedXMin();
        double xlMax = ax.getResolvedXMax();
        double ylMin = ax.getResolvedYMin();
        double ylMax = ax.getResolvedYMax();
        double zlMin = ax.getResolvedZMin();
        double zlMax = ax.getResolvedZMax();

        for (int i = 0; i < xData.length; i++) {
            final double mx = xData[i];
            final double my = yData[i];
            final double mz = zData[i];

            final Color ptColor = (colors != null && i < colors.length) ? colors[i] : color;
            final float ptSize = (markerSizes != null && i < markerSizes.length) ? markerSizes[i] : markerSize;

            final Axes3D.Point3D pt = ax.project(mx, my, mz, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

            list.add(new Primitive3D(pt.z) {
                @Override
                public void draw(Backend backend) {
                    backend.drawScreenMarker(pt.x, pt.y, marker, ptSize, ptColor);
                }
            });
        }
    }
}
