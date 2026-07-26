package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.awt.geom.Path2D;
import java.util.List;

/**
 * 3D Bar Artist. Draws individual 3D boxes (bars) with specified dimensions.
 */
public class Bar3D extends Artist implements Artist3D {

    private final double[] xData;
    private final double[] yData;
    private final double[] zData;
    private final double[] dx;
    private final double[] dy;
    private final double[] dz;

    private Color color = new Color(30, 144, 255); // Dodger Blue
    private Color edgeColor = new Color(30, 30, 30, 80);
    private float edgeWidth = 0.8f;

    public Bar3D(double[] x, double[] y, double[] z, double[] dx, double[] dy, double[] dz) {
        this.xData = x;
        this.yData = y;
        this.zData = z;
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
    }

    public double[] getXData() { return xData; }
    public double[] getYData() { return yData; }
    public double[] getZData() { return zData; }
    public double[] getDx() { return dx; }
    public double[] getDy() { return dy; }
    public double[] getDz() { return dz; }

    public void setColor(Color color) { this.color = color; }
    public void setEdgeColor(Color edgeColor) { this.edgeColor = edgeColor; }
    public void setEdgeWidth(float edgeWidth) { this.edgeWidth = edgeWidth; }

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
            double x = xData[i];
            double y = yData[i];
            double z = zData[i];
            double w = dx[i];
            double d = dy[i];
            double h = dz[i];

            // 6 faces of this bar
            // Z-bottom face
            addFace(ax, x, y, z, x + w, y, z, x + w, y + d, z, x, y + d, z, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, color, list);
            // Z-top face
            addFace(ax, x, y, z + h, x, y + d, z + h, x + w, y + d, z + h, x + w, y, z + h, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, color, list);
            // X-left face
            addFace(ax, x, y, z, x, y + d, z, x, y + d, z + h, x, y, z + h, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, color, list);
            // X-right face
            addFace(ax, x + w, y, z, x + w, y, z + h, x + w, y + d, z + h, x + w, y + d, z, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, color, list);
            // Y-front face
            addFace(ax, x, y, z, x + w, y, z, x + w, y, z + h, x, y, z + h, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, color, list);
            // Y-back face
            addFace(ax, x, y + d, z, x, y + d, z + h, x + w, y + d, z + h, x + w, y + d, z, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, color, list);
        }
    }

    private void addFace(Axes3D ax,
                         double xa, double ya, double za,
                         double xb, double yb, double zb,
                         double xc, double yc, double zc,
                         double xd, double yd, double zd,
                         double xlMin, double xlMax, double ylMin, double ylMax, double zlMin, double zlMax,
                         double vx, double vy, double vw, double vh,
                         Color faceCol, List<Primitive3D> list) {

        final Axes3D.Point3D pA = ax.project(xa, ya, za, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
        final Axes3D.Point3D pB = ax.project(xb, yb, zb, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
        final Axes3D.Point3D pC = ax.project(xc, yc, zc, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
        final Axes3D.Point3D pD = ax.project(xd, yd, zd, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

        double depth = (pA.z + pB.z + pC.z + pD.z) / 4.0;

        // Diffuse lighting shading
        double shadeFactor = 1.0;
        if (ax.isDiffuseShading()) {
            double ux = pB.rx - pA.rx;
            double uy = pB.ry - pA.ry;
            double uz = pB.rz - pA.rz;
            double vxCoord = pD.rx - pA.rx;
            double vyCoord = pD.ry - pA.ry;
            double vzCoord = pD.rz - pA.rz;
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
            (int) Math.max(0, Math.min(255, faceCol.getRed() * shadeFactor)),
            (int) Math.max(0, Math.min(255, faceCol.getGreen() * shadeFactor)),
            (int) Math.max(0, Math.min(255, faceCol.getBlue() * shadeFactor)),
            faceCol.getAlpha()
        );

        list.add(new Primitive3D(depth) {
            @Override
            public void draw(Backend backend) {
                Path2D.Double path = new Path2D.Double();
                path.moveTo(pA.x, pA.y);
                path.lineTo(pB.x, pB.y);
                path.lineTo(pC.x, pC.y);
                path.lineTo(pD.x, pD.y);
                path.closePath();
                backend.drawScreenPath(path, edgeColor, fillCol, edgeWidth);
            }
        });
    }
}
