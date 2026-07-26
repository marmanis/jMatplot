package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.awt.geom.Path2D;
import java.util.List;

/**
 * 3D Voxel Artist. Volumetric rendering using filled cubes (voxels) on a grid.
 */
public class Voxel3D extends Artist implements Artist3D {

    private final double[] xBounds;
    private final double[] yBounds;
    private final double[] zBounds;
    private final boolean[][][] filled;

    private Color color = new Color(30, 144, 255); // Dodger Blue
    private Color[][][] voxelColors = null;
    private Color edgeColor = new Color(30, 30, 30, 80);
    private float edgeWidth = 0.8f;

    public Voxel3D(double[] xBounds, double[] yBounds, double[] zBounds, boolean[][][] filled) {
        this.xBounds = xBounds;
        this.yBounds = yBounds;
        this.zBounds = zBounds;
        this.filled = filled;
    }

    public double[] getXBounds() { return xBounds; }
    public double[] getYBounds() { return yBounds; }
    public double[] getZBounds() { return zBounds; }

    public void setColor(Color color) { this.color = color; }
    public void setVoxelColors(Color[][][] colors) { this.voxelColors = colors; }
    public void setEdgeColor(Color edgeColor) { this.edgeColor = edgeColor; }
    public void setEdgeWidth(float edgeWidth) { this.edgeWidth = edgeWidth; }

    @Override
    public void draw(Backend backend) {
        // Handled by parent Axes3D via collectPrimitives
    }

    @Override
    public void collectPrimitives(Axes3D ax, com.marmanis.jMatplot.backend.Backend backend, List<Primitive3D> list) {
        if (!isVisible() || filled == null || filled.length == 0) return;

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

        int dimX = filled.length;
        int dimY = filled[0].length;
        int dimZ = filled[0][0].length;

        // Iterate over all voxels
        for (int i = 0; i < dimX; i++) {
            for (int j = 0; j < dimY; j++) {
                for (int k = 0; k < dimZ; k++) {
                    if (!filled[i][j][k]) continue;

                    double x1 = xBounds[i], x2 = xBounds[i + 1];
                    double y1 = yBounds[j], y2 = yBounds[j + 1];
                    double z1 = zBounds[k], z2 = zBounds[k + 1];

                    final Color faceCol = (voxelColors != null && i < voxelColors.length && j < voxelColors[i].length && k < voxelColors[i][j].length)
                            ? voxelColors[i][j][k] : color;

                    // Add visible faces
                    // X-left (i-1)
                    if (i == 0 || !filled[i - 1][j][k]) {
                        addFace(ax, x1, y1, z1, x1, y2, z1, x1, y2, z2, x1, y1, z2, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, faceCol, list);
                    }
                    // X-right (i+1)
                    if (i == dimX - 1 || !filled[i + 1][j][k]) {
                        addFace(ax, x2, y1, z1, x2, y1, z2, x2, y2, z2, x2, y2, z1, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, faceCol, list);
                    }
                    // Y-front (j-1)
                    if (j == 0 || !filled[i][j - 1][k]) {
                        addFace(ax, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, faceCol, list);
                    }
                    // Y-back (j+1)
                    if (j == dimY - 1 || !filled[i][j + 1][k]) {
                        addFace(ax, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, faceCol, list);
                    }
                    // Z-bottom (k-1)
                    if (k == 0 || !filled[i][j][k - 1]) {
                        addFace(ax, x1, y1, z1, x2, y1, z1, x2, y2, z1, x1, y2, z1, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, faceCol, list);
                    }
                    // Z-top (k+1)
                    if (k == dimZ - 1 || !filled[i][j][k + 1]) {
                        addFace(ax, x1, y1, z2, x1, y2, z2, x2, y2, z2, x2, y1, z2, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, faceCol, list);
                    }
                }
            }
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
