package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.awt.geom.Path2D;
import java.util.List;

/**
 * 3D Surface and Wireframe Artist.
 */
public class Surface3D extends Artist implements Artist3D {

    private double[][] xData;
    private double[][] yData;
    private double[][] zData;
    private final boolean wireframe;

    private int rstride = 1;
    private int cstride = 1;

    private Color color = new Color(135, 206, 250); // Light Sky Blue
    private Colormap colormap = null;
    private boolean checkerboard = false;
    private Color checkerColor1 = Color.WHITE;
    private Color checkerColor2 = Color.BLACK;

    private Color edgeColor = new Color(50, 50, 50, 50); // transparent dark outline
    private float edgeWidth = 0.5f;
    private float lineWidth = 1.0f;

    public Surface3D(double[][] X, double[][] Y, double[][] Z, boolean wireframe) {
        this.xData = X;
        this.yData = Y;
        this.zData = Z;
        this.wireframe = wireframe;
    }

    public double[][] getXData() { return xData; }
    public double[][] getYData() { return yData; }
    public double[][] getZData() { return zData; }

    public void setXData(double[][] xData) { this.xData = xData; }
    public void setYData(double[][] yData) { this.yData = yData; }
    public void setZData(double[][] zData) { this.zData = zData; }

    public void setRstride(int rstride) { this.rstride = Math.max(1, rstride); }
    public void setCstride(int cstride) { this.cstride = Math.max(1, cstride); }
    public void setLineWidth(float lineWidth) { this.lineWidth = lineWidth; }

    public void setColor(Color color) { this.color = color; }
    public void setColormap(Colormap colormap) { this.colormap = colormap; }
    public void setCheckerboard(boolean checkerboard) { this.checkerboard = checkerboard; }
    public void setCheckerColors(Color c1, Color c2) {
        this.checkerColor1 = c1;
        this.checkerColor2 = c2;
    }

    public void setEdgeColor(Color edgeColor) { this.edgeColor = edgeColor; }
    public void setEdgeWidth(float edgeWidth) { this.edgeWidth = edgeWidth; }

    @Override
    public void draw(Backend backend) {
        // Handled by parent Axes3D via collectPrimitives
    }

    @Override
    public void collectPrimitives(Axes3D ax, com.marmanis.jMatplot.backend.Backend backend, List<Primitive3D> list) {
        if (!isVisible() || xData == null || xData.length < 2 || xData[0].length < 2) return;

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

        int rows = xData.length;
        int cols = xData[0].length;

        // Iterate over cells with given stride
        for (int r = 0; r < rows - 1; r += rstride) {
            for (int c = 0; c < cols - 1; c += cstride) {
                // Ensure we don't go out of bounds
                int nr = Math.min(r + rstride, rows - 1);
                int nc = Math.min(c + cstride, cols - 1);

                // Define cell corners
                final double x00 = xData[r][c];
                final double y00 = yData[r][c];
                final double z00 = zData[r][c];

                final double x10 = xData[nr][c];
                final double y10 = yData[nr][c];
                final double z10 = zData[nr][c];

                final double x11 = xData[nr][nc];
                final double y11 = yData[nr][nc];
                final double z11 = zData[nr][nc];

                final double x01 = xData[r][nc];
                final double y01 = yData[r][nc];
                final double z01 = zData[r][nc];

                // Project 4 corners
                final Axes3D.Point3D pt00 = ax.project(x00, y00, z00, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                final Axes3D.Point3D pt10 = ax.project(x10, y10, z10, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                final Axes3D.Point3D pt11 = ax.project(x11, y11, z11, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                final Axes3D.Point3D pt01 = ax.project(x01, y01, z01, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

                double avgDepth = (pt00.z + pt10.z + pt11.z + pt01.z) / 4.0;
                final double avgZ = (z00 + z10 + z11 + z01) / 4.0;

                // Color calculation
                Color faceColorResolved = color;
                if (colormap != null) {
                    double normZ = (zlMax == zlMin) ? 0.5 : (avgZ - zlMin) / (zlMax - zlMin);
                    faceColorResolved = colormap.getColor(normZ);
                } else if (checkerboard) {
                    // checkerboard based on grid indices
                    faceColorResolved = ((r / rstride + c / cstride) % 2 == 0) ? checkerColor1 : checkerColor2;
                }

                // Diffuse lighting shading
                double shadeFactor = 1.0;
                if (ax.isDiffuseShading()) {
                    double ux = pt10.rx - pt00.rx;
                    double uy = pt10.ry - pt00.ry;
                    double uz = pt10.rz - pt00.rz;
                    double vxCoord = pt01.rx - pt00.rx;
                    double vyCoord = pt01.ry - pt00.ry;
                    double vzCoord = pt01.rz - pt00.rz;
                    double nx = uy * vzCoord - uz * vyCoord;
                    double ny = uz * vxCoord - ux * vzCoord;
                    double nz = ux * vyCoord - uy * vxCoord;
                    double len = Math.sqrt(nx * nx + ny * ny + nz * nz);
                    if (len > 0) { nx /= len; ny /= len; nz /= len; }
                    double dot = nx * (-0.485) + ny * 0.485 + nz * 0.728;
                    double ambient = ax.getAmbientLight();
                    shadeFactor = ambient + (1.0 - ambient) * Math.abs(dot);
                }

                final Color fillCol = new Color(
                    (int) Math.max(0, Math.min(255, faceColorResolved.getRed() * shadeFactor)),
                    (int) Math.max(0, Math.min(255, faceColorResolved.getGreen() * shadeFactor)),
                    (int) Math.max(0, Math.min(255, faceColorResolved.getBlue() * shadeFactor)),
                    faceColorResolved.getAlpha()
                );
                final int finalR = r;
                final int finalC = c;

                list.add(new Primitive3D(avgDepth) {
                    @Override
                    public void draw(Backend backend) {
                        if (wireframe) {
                            // Draw boundary lines
                            backend.drawScreenLine(pt00.x, pt00.y, pt10.x, pt10.y, color, lineWidth);
                            backend.drawScreenLine(pt10.x, pt10.y, pt11.x, pt11.y, color, lineWidth);
                            backend.drawScreenLine(pt11.x, pt11.y, pt01.x, pt01.y, color, lineWidth);
                            backend.drawScreenLine(pt01.x, pt01.y, pt00.x, pt00.y, color, lineWidth);
                        } else {
                            Path2D.Double path = new Path2D.Double();
                            path.moveTo(pt00.x, pt00.y);
                            path.lineTo(pt10.x, pt10.y);
                            path.lineTo(pt11.x, pt11.y);
                            path.lineTo(pt01.x, pt01.y);
                            path.closePath();
                            backend.drawScreenPath(path, edgeColor, fillCol, edgeWidth);
                        }
                    }
                });
            }
        }
    }
}
