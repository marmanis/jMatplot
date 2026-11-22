package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Axes3D implements 3D plotting capabilities, projecting 3D coordinates (x, y, z)
 * onto a 2D viewport using orthographic or perspective projection.
 *
 * It uses the Painter's Algorithm (depth sorting) to render elements (lines, polygons,
 * markers, text) in correct back-to-front order.
 */
public class Axes3D extends Axes {

    // View orientation (degrees)
    private double elev = 0.0;
    private double azim = -45.0;
    private String projType = "persp";

    // Plot style and projection configuration
    private Color wallColor = new Color(228, 228, 228);
    private Color gridColor = Color.WHITE;
    private double cameraDistance = 2.0;
    private boolean diffuseShading = true;
    private double ambientLight = 0.55;
    private double paddingPercent = 0.0;

    // 3D limits
    private double zMin = Double.POSITIVE_INFINITY;
    private double zMax = Double.NEGATIVE_INFINITY;
    private Double zLimMin = null;
    private Double zLimMax = null;

    private double offsetX = 0.0;
    private double offsetY = 0.0;

    private double xMin3D = Double.POSITIVE_INFINITY;
    private double xMax3D = Double.NEGATIVE_INFINITY;
    private double yMin3D = Double.POSITIVE_INFINITY;
    private double yMax3D = Double.NEGATIVE_INFINITY;

    private Double xLimMin3D = null;
    private Double xLimMax3D = null;
    private Double yLimMin3D = null;
    private Double yLimMax3D = null;

    private String zlabel = "";

    // Ticks
    private double[] customXTickPositions3D = null;
    private String[] customXTickLabels3D = null;
    private double[] customYTickPositions3D = null;
    private String[] customYTickLabels3D = null;
    private double[] customZTickPositions3D = null;
    private String[] customZTickLabels3D = null;

    public static class Point3D {
        public final double x;
        public final double y;
        public final double z; // depth (rotated Z)
        public double rx;
        public double ry;
        public double rz;

        public Point3D(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        public Point3D(double x, double y, double z, double rx, double ry, double rz) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.rx = rx;
            this.ry = ry;
            this.rz = rz;
        }
    }

    private static class Face3D {
        public final String name;
        public final double cx, cy, cz; // center
        public final double[][] corners;

        public Face3D(String name, double cx, double cy, double cz, double[][] corners) {
            this.name = name;
            this.cx = cx;
            this.cy = cy;
            this.cz = cz;
            this.corners = corners;
        }
    }

    private static final Face3D[] FACES = new Face3D[]{
        new Face3D("x_min", -0.5, 0, 0, new double[][]{{-0.5, -0.5, -0.5}, {-0.5, 0.5, -0.5}, {-0.5, 0.5, 0.5}, {-0.5, -0.5, 0.5}}),
        new Face3D("x_max", 0.5, 0, 0, new double[][]{{0.5, -0.5, -0.5}, {0.5, -0.5, 0.5}, {0.5, 0.5, 0.5}, {0.5, 0.5, -0.5}}),
        new Face3D("y_min", 0, -0.5, 0, new double[][]{{-0.5, -0.5, -0.5}, {0.5, -0.5, -0.5}, {0.5, -0.5, 0.5}, {-0.5, -0.5, 0.5}}),
        new Face3D("y_max", 0, 0.5, 0, new double[][]{{-0.5, 0.5, -0.5}, {-0.5, 0.5, 0.5}, {0.5, 0.5, 0.5}, {0.5, 0.5, -0.5}}),
        new Face3D("z_min", 0, 0, -0.5, new double[][]{{-0.5, -0.5, -0.5}, {0.5, -0.5, -0.5}, {0.5, 0.5, -0.5}, {-0.5, 0.5, -0.5}}),
        new Face3D("z_max", 0, 0, 0.5, new double[][]{{-0.5, -0.5, 0.5}, {-0.5, 0.5, 0.5}, {0.5, 0.5, 0.5}, {0.5, -0.5, 0.5}})
    };

    public Axes3D(Figure figure) {
        super(figure);
        this.scaleFactor = 0.65;
    }

    public void view_init(double elev, double azim) {
        this.elev = elev;
        this.azim = azim;
    }

    public double getElev() { return elev; }
    public double getAzim() { return azim; }

    public void setElevation(double elev) { this.elev = Math.max(-90.0, Math.min(90.0, elev)); }
    public void setAzimuth(double azim) { this.azim = (azim % 360.0); }

    public Color getWallColor() { return wallColor; }
    public void setWallColor(Color c) { this.wallColor = c; }
    public Color getGridColor() { return gridColor; }
    public void setGridColor(Color c) { this.gridColor = c; }
    public boolean isShowGridX() { return showGridX; }
    public void setShowGridX(boolean b) { this.showGridX = b; }
    public boolean isShowGridY() { return showGridY; }
    public void setShowGridY(boolean b) { this.showGridY = b; }
    public boolean isShowGridZ() { return showGridZ; }
    public void setShowGridZ(boolean b) { this.showGridZ = b; }
    public double getCameraDistance() { return cameraDistance; }
    public void setCameraDistance(double d) { this.cameraDistance = Math.max(1.1, Math.min(10.0, d)); }
    public boolean isDiffuseShading() { return diffuseShading; }
    public void setDiffuseShading(boolean b) { this.diffuseShading = b; }
    public double getAmbientLight() { return ambientLight; }
    public void setAmbientLight(double val) { this.ambientLight = Math.max(0.0, Math.min(1.0, val)); }
    public double getPaddingPercent() { return paddingPercent; }
    public void setPaddingPercent(double val) { this.paddingPercent = Math.max(0.0, Math.min(50.0, val)); }
    public String getProjType() { return projType; }
    public void setProjType(String projType) { this.projType = projType; }

    @Override
    public void setXLim(double min, double max) {
        this.xLimMin3D = min;
        this.xLimMax3D = max;
    }

    @Override
    public void setYLim(double min, double max) {
        this.yLimMin3D = min;
        this.yLimMax3D = max;
    }

    public void setZLim(double min, double max) {
        this.zLimMin = min;
        this.zLimMax = max;
    }

    public void setZLabel(String label) {
        this.zlabel = label;
    }

    public String getZLabel() { return zlabel; }

    @Override
    public void setXTicks(double[] ticks, String[] labels) {
        this.customXTickPositions3D = ticks;
        this.customXTickLabels3D = labels;
    }

    @Override
    public void setYTickLabels(double[] positions, String[] labels) {
        this.customYTickPositions3D = positions;
        this.customYTickLabels3D = labels;
    }

    public void setZTicks(double[] ticks, String[] labels) {
        this.customZTickPositions3D = ticks;
        this.customZTickLabels3D = labels;
    }



    public double getResolvedXMin() {
        double minVal = (xLimMin3D != null) ? xLimMin3D : xMin3D;
        if (Double.isInfinite(minVal)) return 0;
        double maxVal = (xLimMax3D != null) ? xLimMax3D : xMax3D;
        if (Double.isInfinite(maxVal)) return minVal;
        if (paddingPercent > 0) {
            minVal -= (maxVal - minVal) * (paddingPercent / 100.0);
        }
        return minVal;
    }

    public double getResolvedXMax() {
        double minVal = (xLimMin3D != null) ? xLimMin3D : xMin3D;
        double maxVal = (xLimMax3D != null) ? xLimMax3D : xMax3D;
        if (Double.isInfinite(maxVal)) return 1;
        if (Double.isInfinite(minVal)) return maxVal;
        if (paddingPercent > 0) {
            maxVal += (maxVal - minVal) * (paddingPercent / 100.0);
        }
        return maxVal;
    }

    public double getResolvedYMin() {
        double minVal = (yLimMin3D != null) ? yLimMin3D : yMin3D;
        if (Double.isInfinite(minVal)) return 0;
        double maxVal = (yLimMax3D != null) ? yLimMax3D : yMax3D;
        if (Double.isInfinite(maxVal)) return minVal;
        if (paddingPercent > 0) {
            minVal -= (maxVal - minVal) * (paddingPercent / 100.0);
        }
        return minVal;
    }

    public double getResolvedYMax() {
        double minVal = (yLimMin3D != null) ? yLimMin3D : yMin3D;
        double maxVal = (yLimMax3D != null) ? yLimMax3D : yMax3D;
        if (Double.isInfinite(maxVal)) return 1;
        if (Double.isInfinite(minVal)) return maxVal;
        if (paddingPercent > 0) {
            maxVal += (maxVal - minVal) * (paddingPercent / 100.0);
        }
        return maxVal;
    }

    public double getResolvedZMin() {
        double minVal = (zLimMin != null) ? zLimMin : zMin;
        if (Double.isInfinite(minVal)) return 0;
        double maxVal = (zLimMax != null) ? zLimMax : zMax;
        if (Double.isInfinite(maxVal)) return minVal;
        if (paddingPercent > 0) {
            minVal -= (maxVal - minVal) * (paddingPercent / 100.0);
        }
        return minVal;
    }

    public double getResolvedZMax() {
        double minVal = (zLimMin != null) ? zLimMin : zMin;
        double maxVal = (zLimMax != null) ? zLimMax : zMax;
        if (Double.isInfinite(maxVal)) return 1;
        if (Double.isInfinite(minVal)) return maxVal;
        if (paddingPercent > 0) {
            maxVal += (maxVal - minVal) * (paddingPercent / 100.0);
        }
        return maxVal;
    }

    // ─── 3D Projection math ──────────────────────────────────────────────────

    public Point3D project(double x, double y, double z,
                           double xlMin, double xlMax,
                           double ylMin, double ylMax,
                           double zlMin, double zlMax,
                           double vx, double vy, double vw, double vh) {
        // 1. Normalize coordinates to [-0.5, 0.5] unit cube range
        double xRange = xlMax - xlMin;
        double yRange = ylMax - ylMin;
        double zRange = zlMax - zlMin;

        double xn = (xRange == 0) ? 0 : (x - (xlMax + xlMin) / 2.0) / xRange;
        double yn = (yRange == 0) ? 0 : (y - (ylMax + ylMin) / 2.0) / yRange;
        double zn = (zRange == 0) ? 0 : (z - (zlMax + zlMin) / 2.0) / zRange;

        // 2. Rotate by azimuth and elevation (in radians)
        double theta = Math.toRadians(azim);
        double phi = Math.toRadians(elev);

        // Rotate around Z axis (azimuth)
        double x1 = xn * Math.cos(theta) - yn * Math.sin(theta);
        double y1 = xn * Math.sin(theta) + yn * Math.cos(theta);
        double z1 = zn;

        // Rotate around X axis (elevation)
        double x2 = x1;
        double y2 = y1 * Math.cos(phi) - z1 * Math.sin(phi);
        double z2 = y1 * Math.sin(phi) + z1 * Math.cos(phi);

        // 3. Coordinate mapping from unit cube to viewport pixels
        double screenX, screenY;
        double minDim = Math.min(vw, vh);

        if ("persp".equals(projType)) {
            double d = cameraDistance; // camera distance
            double scale = d / (d - z2);
            screenX = (vx + vw / 2.0 + offsetX) + x2 * scale * minDim * scaleFactor;
            screenY = (vy + vh / 2.0 - offsetY) - y2 * scale * minDim * scaleFactor;
        } else {
            screenX = (vx + vw / 2.0 + offsetX) + x2 * minDim * scaleFactor;
            screenY = (vy + vh / 2.0 - offsetY) - y2 * minDim * scaleFactor;
        }

        return new Point3D(screenX, screenY, z2, x2, y2, z2);
    }

    @Override
    public void pan(double dx, double dy, double vw, double vh) {
        offsetX += dx;
        offsetY -= dy; // Screen Y goes down, but offset Y goes up
    }

    // ─── Limit management ────────────────────────────────────────────────────

    private void updateLimits3D(double[] x, double[] y, double[] z) {
        if (x != null) for (double v : x) { xMin3D = Math.min(xMin3D, v); xMax3D = Math.max(xMax3D, v); }
        if (y != null) for (double v : y) { yMin3D = Math.min(yMin3D, v); yMax3D = Math.max(yMax3D, v); }
        if (z != null) for (double v : z) { zMin = Math.min(zMin, v); zMax = Math.max(zMax, v); }
    }

    private void updateLimits3D(double[][] x, double[][] y, double[][] z) {
        if (x != null) for (double[] r : x) for (double v : r) { xMin3D = Math.min(xMin3D, v); xMax3D = Math.max(xMax3D, v); }
        if (y != null) for (double[] r : y) for (double v : r) { yMin3D = Math.min(yMin3D, v); yMax3D = Math.max(yMax3D, v); }
        if (z != null) for (double[] r : z) for (double v : r) { zMin = Math.min(zMin, v); zMax = Math.max(zMax, v); }
    }

    private void autoScaleLimits() {
        xMin3D = Double.POSITIVE_INFINITY; xMax3D = Double.NEGATIVE_INFINITY;
        yMin3D = Double.POSITIVE_INFINITY; yMax3D = Double.NEGATIVE_INFINITY;
        zMin = Double.POSITIVE_INFINITY; zMax = Double.NEGATIVE_INFINITY;

        for (Artist a : getArtists()) {
            if (a instanceof Line3D) {
                Line3D l = (Line3D) a;
                updateLimits3D(l.getXData(), l.getYData(), l.getZData());
            } else if (a instanceof Scatter3D) {
                Scatter3D s = (Scatter3D) a;
                updateLimits3D(s.getXData(), s.getYData(), s.getZData());
            } else if (a instanceof Surface3D) {
                Surface3D s = (Surface3D) a;
                updateLimits3D(s.getXData(), s.getYData(), s.getZData());
            } else if (a instanceof Voxel3D) {
                Voxel3D v = (Voxel3D) a;
                updateLimits3D(v.getXBounds(), v.getYBounds(), v.getZBounds());
            } else if (a instanceof Bar3D) {
                Bar3D b = (Bar3D) a;
                double[] x = b.getXData();
                double[] y = b.getYData();
                double[] z = b.getZData();
                double[] dx = b.getDx();
                double[] dy = b.getDy();
                double[] dz = b.getDz();
                for (int i = 0; i < x.length; i++) {
                    updateLimits3D(new double[]{x[i], x[i] + dx[i]}, new double[]{y[i], y[i] + dy[i]}, new double[]{z[i], z[i] + dz[i]});
                }
            } else if (a instanceof Text3D) {
                Text3D t = (Text3D) a;
                updateLimits3D(new double[]{t.getX()}, new double[]{t.getY()}, new double[]{t.getZ()});
            }
        }
    }

    // ─── Drawing ─────────────────────────────────────────────────────────────

    @Override
    public void draw(Backend backend) {
        if (!isVisible()) return;

        // 1. Viewport Setup
        java.awt.geom.Rectangle2D pos = getPosition();
        backend.setViewport(pos.getX(), pos.getY(), pos.getWidth(), pos.getHeight());
        double vx = backend.getVx();
        double vy = backend.getVy();
        double vw = backend.getVw();
        double vh = backend.getVh();

        // Save clip if any
        backend.setDataClip(true);

        // 2. Resolve data limits
        autoScaleLimits();
        double xlMin = getResolvedXMin();
        double xlMax = getResolvedXMax();
        double ylMin = getResolvedYMin();
        double ylMax = getResolvedYMax();
        double zlMin = getResolvedZMin();
        double zlMax = getResolvedZMax();

        // Fallbacks
        if (Double.isInfinite(xlMin) || xlMin == xlMax) { xlMin = 0; xlMax = 1; }
        if (Double.isInfinite(ylMin) || ylMin == ylMax) { ylMin = 0; ylMax = 1; }
        if (Double.isInfinite(zlMin) || zlMin == zlMax) { zlMin = 0; zlMax = 1; }

        // Compute ticks
        double[] xTicks = (customXTickPositions3D != null) ? customXTickPositions3D : niceTicks(xlMin, xlMax, 6);
        double[] yTicks = (customYTickPositions3D != null) ? customYTickPositions3D : niceTicks(ylMin, ylMax, 6);
        double[] zTicks = (customZTickPositions3D != null) ? customZTickPositions3D : niceTicks(zlMin, zlMax, 6);

        // 3. Project Face Centers to find the 3 back faces
        List<Face3D> sortedFaces = new ArrayList<>();
        for (Face3D face : FACES) {
            sortedFaces.add(face);
        }
        sortedFaces.sort(new Comparator<Face3D>() {
            @Override
            public int compare(Face3D f1, Face3D f2) {
                Point3D p1 = project(f1.cx, f1.cy, f1.cz, -0.5, 0.5, -0.5, 0.5, -0.5, 0.5, vx, vy, vw, vh);
                Point3D p2 = project(f2.cx, f2.cy, f2.cz, -0.5, 0.5, -0.5, 0.5, -0.5, 0.5, vx, vy, vw, vh);
                return Double.compare(p1.z, p2.z); // Ascending (furthest first)
            }
        });

        // The first 3 faces are the back walls
        List<Face3D> backFaces = sortedFaces.subList(0, 3);

        // Fill back wall backgrounds and draw grid lines on them
        for (Face3D face : backFaces) {
            Path2D.Double path = new java.awt.geom.Path2D.Double();
            Point3D pt0 = project(face.corners[0][0], face.corners[0][1], face.corners[0][2], -0.5, 0.5, -0.5, 0.5, -0.5, 0.5, vx, vy, vw, vh);
            path.moveTo(pt0.x, pt0.y);
            for (int k = 1; k < 4; k++) {
                Point3D pt = project(face.corners[k][0], face.corners[k][1], face.corners[k][2], -0.5, 0.5, -0.5, 0.5, -0.5, 0.5, vx, vy, vw, vh);
                path.lineTo(pt.x, pt.y);
            }
            path.closePath();
            backend.drawScreenPath(path, null, wallColor, 0);

            // Draw grids on the back face
            drawGridOnFace(face.name, xTicks, yTicks, zTicks, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, backend);
        }

        // Draw spines around the back faces
        for (Face3D face : backFaces) {
            for (int k = 0; k < 4; k++) {
                Point3D pt1 = project(face.corners[k][0], face.corners[k][1], face.corners[k][2], -0.5, 0.5, -0.5, 0.5, -0.5, 0.5, vx, vy, vw, vh);
                Point3D pt2 = project(face.corners[(k+1)%4][0], face.corners[(k+1)%4][1], face.corners[(k+1)%4][2], -0.5, 0.5, -0.5, 0.5, -0.5, 0.5, vx, vy, vw, vh);
                backend.drawScreenLine(pt1.x, pt1.y, pt2.x, pt2.y, new Color(180, 180, 180), 1.0f);
            }
        }

        // 4. Collect and Sort Primitives from 3D Artists
        List<Primitive3D> primitives = new ArrayList<>();
        for (Artist a : getArtists()) {
            if (a instanceof Artist3D) {
                ((Artist3D) a).collectPrimitives(this, backend, primitives);
            }
        }
        // Sort primitives by depth (furthest first, i.e., smallest Z depth value first)
        primitives.sort((p1, p2) -> Double.compare(p1.depth, p2.depth));

        // Render all 3D primitives
        for (Primitive3D p : primitives) {
            p.draw(backend);
        }

        // Disable clip for spines, ticks and labels
        backend.setDataClip(false);

        // 5. Draw Ticks and Labels on Front Borders of the Back Panes
        drawAxisTicksAndLabels("X", xTicks, customXTickLabels3D, backFaces, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, backend);
        drawAxisTicksAndLabels("Y", yTicks, customYTickLabels3D, backFaces, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, backend);
        drawAxisTicksAndLabels("Z", zTicks, customZTickLabels3D, backFaces, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh, backend);

        // 6. Draw Figure Labels/Title
        drawAxisLabels(xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, backFaces, vx, vy, vw, vh, backend);
    }

    private void drawGridOnFace(String faceName, double[] xTicks, double[] yTicks, double[] zTicks,
                                 double xlMin, double xlMax, double ylMin, double ylMax, double zlMin, double zlMax,
                                 double vx, double vy, double vw, double vh, Backend backend) {
        Color gridColor = this.gridColor;

        double[] xMinor = showMinorGridX ? generateMinorTicks(xTicks, xlMin, xlMax, false) : new double[0];
        double[] yMinor = showMinorGridY ? generateMinorTicks(yTicks, ylMin, ylMax, false) : new double[0];
        double[] zMinor = showMinorGridZ ? generateMinorTicks(zTicks, zlMin, zlMax, false) : new double[0];

        switch (faceName) {
            case "z_min":
            case "z_max": {
                double zVal = faceName.equals("z_min") ? zlMin : zlMax;
                // Draw lines parallel to Y (at constant X ticks) -> X Axis Grid
                if (showGridX) {
                    float gridWidth = (float) getMajorGridWidthX();
                    float[] majorDash = getDashPattern(getMajorGridStyleX());
                    for (double xt : xTicks) {
                        Point3D p1 = project(xt, ylMin, zVal, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        Point3D p2 = project(xt, ylMax, zVal, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, gridColor, gridWidth, majorDash);
                    }
                    if (showMinorGridX) {
                        Color minorGridColor = new Color(gridColor.getRed(), gridColor.getGreen(), gridColor.getBlue(), (int)(gridColor.getAlpha() * 0.4));
                        float minorGridWidth = (float) getMinorGridWidthX();
                        float[] minorDash = getDashPattern(getMinorGridStyleX());
                        for (double xt : xMinor) {
                            Point3D p1 = project(xt, ylMin, zVal, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            Point3D p2 = project(xt, ylMax, zVal, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, minorGridColor, minorGridWidth, minorDash);
                        }
                    }
                }
                // Draw lines parallel to X (at constant Y ticks) -> Y Axis Grid
                if (showGridY) {
                    float gridWidth = (float) getMajorGridWidthY();
                    float[] majorDash = getDashPattern(getMajorGridStyleY());
                    for (double yt : yTicks) {
                        Point3D p1 = project(xlMin, yt, zVal, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        Point3D p2 = project(xlMax, yt, zVal, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, gridColor, gridWidth, majorDash);
                    }
                    if (showMinorGridY) {
                        Color minorGridColor = new Color(gridColor.getRed(), gridColor.getGreen(), gridColor.getBlue(), (int)(gridColor.getAlpha() * 0.4));
                        float minorGridWidth = (float) getMinorGridWidthY();
                        float[] minorDash = getDashPattern(getMinorGridStyleY());
                        for (double yt : yMinor) {
                            Point3D p1 = project(xlMin, yt, zVal, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            Point3D p2 = project(xlMax, yt, zVal, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, minorGridColor, minorGridWidth, minorDash);
                        }
                    }
                }
                break;
            }
            case "y_min":
            case "y_max": {
                double yVal = faceName.equals("y_min") ? ylMin : ylMax;
                // Draw lines parallel to Z (at constant X ticks) -> X Axis Grid
                if (showGridX) {
                    float gridWidth = (float) getMajorGridWidthX();
                    float[] majorDash = getDashPattern(getMajorGridStyleX());
                    for (double xt : xTicks) {
                        Point3D p1 = project(xt, yVal, zlMin, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        Point3D p2 = project(xt, yVal, zlMax, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, gridColor, gridWidth, majorDash);
                    }
                    if (showMinorGridX) {
                        Color minorGridColor = new Color(gridColor.getRed(), gridColor.getGreen(), gridColor.getBlue(), (int)(gridColor.getAlpha() * 0.4));
                        float minorGridWidth = (float) getMinorGridWidthX();
                        float[] minorDash = getDashPattern(getMinorGridStyleX());
                        for (double xt : xMinor) {
                            Point3D p1 = project(xt, yVal, zlMin, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            Point3D p2 = project(xt, yVal, zlMax, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, minorGridColor, minorGridWidth, minorDash);
                        }
                    }
                }
                // Draw lines parallel to X (at constant Z ticks) -> Z Axis Grid
                if (showGridZ) {
                    float gridWidth = (float) getMajorGridWidthZ();
                    float[] majorDash = getDashPattern(getMajorGridStyleZ());
                    for (double zt : zTicks) {
                        Point3D p1 = project(xlMin, yVal, zt, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        Point3D p2 = project(xlMax, yVal, zt, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, gridColor, gridWidth, majorDash);
                    }
                    if (showMinorGridZ) {
                        Color minorGridColor = new Color(gridColor.getRed(), gridColor.getGreen(), gridColor.getBlue(), (int)(gridColor.getAlpha() * 0.4));
                        float minorGridWidth = (float) getMinorGridWidthZ();
                        float[] minorDash = getDashPattern(getMinorGridStyleZ());
                        for (double zt : zMinor) {
                            Point3D p1 = project(xlMin, yVal, zt, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            Point3D p2 = project(xlMax, yVal, zt, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, minorGridColor, minorGridWidth, minorDash);
                        }
                    }
                }
                break;
            }
            case "x_min":
            case "x_max": {
                double xVal = faceName.equals("x_min") ? xlMin : xlMax;
                // Draw lines parallel to Z (at constant Y ticks) -> Y Axis Grid
                if (showGridY) {
                    float gridWidth = (float) getMajorGridWidthY();
                    float[] majorDash = getDashPattern(getMajorGridStyleY());
                    for (double yt : yTicks) {
                        Point3D p1 = project(xVal, yt, zlMin, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        Point3D p2 = project(xVal, yt, zlMax, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, gridColor, gridWidth, majorDash);
                    }
                    if (showMinorGridY) {
                        Color minorGridColor = new Color(gridColor.getRed(), gridColor.getGreen(), gridColor.getBlue(), (int)(gridColor.getAlpha() * 0.4));
                        float minorGridWidth = (float) getMinorGridWidthY();
                        float[] minorDash = getDashPattern(getMinorGridStyleY());
                        for (double yt : yMinor) {
                            Point3D p1 = project(xVal, yt, zlMin, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            Point3D p2 = project(xVal, yt, zlMax, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, minorGridColor, minorGridWidth, minorDash);
                        }
                    }
                }
                // Draw lines parallel to Y (at constant Z ticks) -> Z Axis Grid
                if (showGridZ) {
                    float gridWidth = (float) getMajorGridWidthZ();
                    float[] majorDash = getDashPattern(getMajorGridStyleZ());
                    for (double zt : zTicks) {
                        Point3D p1 = project(xVal, ylMin, zt, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        Point3D p2 = project(xVal, ylMax, zt, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                        backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, gridColor, gridWidth, majorDash);
                    }
                    if (showMinorGridZ) {
                        Color minorGridColor = new Color(gridColor.getRed(), gridColor.getGreen(), gridColor.getBlue(), (int)(gridColor.getAlpha() * 0.4));
                        float minorGridWidth = (float) getMinorGridWidthZ();
                        float[] minorDash = getDashPattern(getMinorGridStyleZ());
                        for (double zt : zMinor) {
                            Point3D p1 = project(xVal, ylMin, zt, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            Point3D p2 = project(xVal, ylMax, zt, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
                            backend.drawScreenLine(p1.x, p1.y, p2.x, p2.y, minorGridColor, minorGridWidth, minorDash);
                        }
                    }
                }
                break;
            }
        }
    }

    private void drawAxisTicksAndLabels(String axis, double[] ticks, String[] customLabels, List<Face3D> backFaces,
                                         double xlMin, double xlMax, double ylMin, double ylMax, double zlMin, double zlMax,
                                         double vx, double vy, double vw, double vh, Backend backend) {
        // Choose edge from backFaces
        double bestC1 = 0, bestC2 = 0;
        double maxZDepth = Double.NEGATIVE_INFINITY;

        double[] options = {-0.5, 0.5};
        for (double c1 : options) {
            for (double c2 : options) {
                // Check if this edge is on any back face
                boolean isBackEdge = false;
                for (Face3D face : backFaces) {
                    if (isEdgeOnFace(face.name, axis, c1, c2)) {
                        isBackEdge = true;
                        break;
                    }
                }
                if (isBackEdge) {
                    // Compute rotated mid-point depth
                    double mx = axis.equals("X") ? 0 : c1;
                    double my = axis.equals("Y") ? 0 : (axis.equals("X") ? c1 : c2);
                    double mz = axis.equals("Z") ? 0 : c2;
                    Point3D pt = project(mx, my, mz, -0.5, 0.5, -0.5, 0.5, -0.5, 0.5, vx, vy, vw, vh);
                    if (pt.z > maxZDepth) {
                        maxZDepth = pt.z;
                        bestC1 = c1;
                        bestC2 = c2;
                    }
                }
            }
        }

        String fName = getTicksFontName();
        int fSize = getTicksFontSize();
        Color fColor = getTicksFontColor();
        double pad = getTicksPadding();

        if (axis.equals("X")) {
            fName = getXTicksFontName();
            fSize = getXTicksFontSize();
            fColor = getXTicksFontColor();
            pad = getXTicksPadding();
        } else if (axis.equals("Y")) {
            fName = getYTicksFontName();
            fSize = getYTicksFontSize();
            fColor = getYTicksFontColor();
            pad = getYTicksPadding();
        } else if (axis.equals("Z")) {
            fName = getZTicksFontName();
            fSize = getZTicksFontSize();
            fColor = getZTicksFontColor();
            pad = getZTicksPadding();
        }

        // Ticks drawn from the chosen edge:
        // For X: y_val = bestC1 * (ylMax-ylMin) + midY, z_val = bestC2 * (zlMax-zlMin) + midZ
        double ye = bestC1 * (ylMax - ylMin) + (ylMax + ylMin) / 2.0;
        double ze = bestC2 * (zlMax - zlMin) + (zlMax + zlMin) / 2.0;

        double xe = bestC1 * (xlMax - xlMin) + (xlMax + xlMin) / 2.0;
        // for Y: xe, ze
        // for Z: xe, ye (where xe is constant X, ye is constant Y)
        if (axis.equals("Y")) {
            xe = bestC1 * (xlMax - xlMin) + (xlMax + xlMin) / 2.0;
            ze = bestC2 * (zlMax - zlMin) + (zlMax + zlMin) / 2.0;
        } else if (axis.equals("Z")) {
            xe = bestC1 * (xlMax - xlMin) + (xlMax + xlMin) / 2.0;
            ye = bestC2 * (ylMax - ylMin) + (ylMax + ylMin) / 2.0;
        }

        // Draw ticks
        for (int i = 0; i < ticks.length; i++) {
            double tickVal = ticks[i];
            double tx = axis.equals("X") ? tickVal : xe;
            double ty = axis.equals("Y") ? tickVal : ye;
            double tz = axis.equals("Z") ? tickVal : ze;

            // Project tick point
            Point3D pt = project(tx, ty, tz, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

            // Compute tick outward direction vector (away from cube center)
            double od1 = bestC1 > 0 ? 0.04 : -0.04;
            double od2 = bestC2 > 0 ? 0.04 : -0.04;

            double tdx = axis.equals("X") ? 0 : (axis.equals("Y") ? od1 * (xlMax - xlMin) : od1 * (xlMax - xlMin));
            double tdy = axis.equals("Y") ? 0 : (axis.equals("X") ? od1 * (ylMax - ylMin) : od2 * (ylMax - ylMin));
            double tdz = axis.equals("Z") ? 0 : (axis.equals("X") ? od2 * (zlMax - zlMin) : od2 * (zlMax - zlMin));

            Point3D ptEnd = project(tx + tdx, ty + tdy, tz + tdz, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

            // Draw tick mark line
            backend.drawScreenLine(pt.x, pt.y, ptEnd.x, ptEnd.y, new Color(50, 50, 50), (float) getMajorTickWidth());

            // Print Label
            String labelStr = (customLabels != null && i < customLabels.length) ? customLabels[i] : formatTick(tickVal);
            double labelOffsetScale = pad * (2.2 / 11.0);
            Point3D ptLabel = project(tx + tdx * labelOffsetScale, ty + tdy * labelOffsetScale, tz + tdz * labelOffsetScale, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
            backend.drawScreenText(labelStr, ptLabel.x - 4, ptLabel.y + 4, fColor, fName, fSize);
        }

        // Draw minor ticks
        if (showMinorTicks) {
            double[] minorTicks = generateMinorTicks(ticks, axis.equals("X") ? xlMin : (axis.equals("Y") ? ylMin : zlMin),
                                                    axis.equals("X") ? xlMax : (axis.equals("Y") ? ylMax : zlMax), false);
            for (double tickVal : minorTicks) {
                double tx = axis.equals("X") ? tickVal : xe;
                double ty = axis.equals("Y") ? tickVal : ye;
                double tz = axis.equals("Z") ? tickVal : ze;

                Point3D pt = project(tx, ty, tz, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

                double od1 = bestC1 > 0 ? 0.04 : -0.04;
                double od2 = bestC2 > 0 ? 0.04 : -0.04;

                double scale = 0.6;
                double tdx = axis.equals("X") ? 0 : (axis.equals("Y") ? od1 * (xlMax - xlMin) : od1 * (xlMax - xlMin)) * scale;
                double tdy = axis.equals("Y") ? 0 : (axis.equals("X") ? od1 * (ylMax - ylMin) : od2 * (ylMax - ylMin)) * scale;
                double tdz = axis.equals("Z") ? 0 : (axis.equals("X") ? od2 * (zlMax - zlMin) : od2 * (zlMax - zlMin)) * scale;

                Point3D ptEnd = project(tx + tdx, ty + tdy, tz + tdz, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

                backend.drawScreenLine(pt.x, pt.y, ptEnd.x, ptEnd.y, new Color(50, 50, 50), (float) getMinorTickWidth());
            }
        }

        // Print the main axis label next to the ticks dynamically
        String axisLabel = "";
        if (axis.equals("X")) {
            axisLabel = getXLabel().isEmpty() ? "X" : getXLabel();
        } else if (axis.equals("Y")) {
            axisLabel = getYLabel().isEmpty() ? "Y" : getYLabel();
        } else if (axis.equals("Z")) {
            axisLabel = zlabel.isEmpty() ? "Z" : zlabel;
        }

        double midX = (xlMax + xlMin) / 2.0;
        double midY = (ylMax + ylMin) / 2.0;
        double midZ = (zlMax + zlMin) / 2.0;

        double lx = axis.equals("X") ? midX : xe;
        double ly = axis.equals("Y") ? midY : ye;
        double lz = axis.equals("Z") ? midZ : ze;

        double od1 = bestC1 > 0 ? 0.04 : -0.04;
        double od2 = bestC2 > 0 ? 0.04 : -0.04;

        double ldx = axis.equals("X") ? 0 : (axis.equals("Y") ? od1 * (xlMax - xlMin) : od1 * (xlMax - xlMin));
        double ldy = axis.equals("Y") ? 0 : (axis.equals("X") ? od1 * (ylMax - ylMin) : od2 * (ylMax - ylMin));
        double ldz = axis.equals("Z") ? 0 : (axis.equals("X") ? od2 * (zlMax - zlMin) : od2 * (zlMax - zlMin));

        double mainLabelOffset = getLabelPadding() * (4.2 / 26.0);
        Point3D ptMainLabel = project(lx + ldx * mainLabelOffset, ly + ldy * mainLabelOffset, lz + ldz * mainLabelOffset, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
        backend.drawScreenText(axisLabel, ptMainLabel.x - axisLabel.length() * 3.5, ptMainLabel.y + 4, getLabelFontColor(), getLabelFontName(), getLabelFontSize());
    }

    private void drawAxisLabels(double xlMin, double xlMax, double ylMin, double ylMax, double zlMin, double zlMax,
                                 List<Face3D> backFaces, double vx, double vy, double vw, double vh, Backend backend) {
        if (!getTitle().isEmpty()) {
            double textW = backend.measureTextWidth(getTitle(), getTitleFontName(), getTitleFontSize());
            double titleX = (vx + vw / 2.0) - textW / 2.0;
            backend.drawScreenText(getTitle(), titleX, vy + 25 + (getTitlePadding() - 6.0), getTitleFontColor(), getTitleFontName(), getTitleFontSize());
        }
    }

    private boolean isEdgeOnFace(String faceName, String axis, double c1, double c2) {
        if (axis.equals("X")) {
            if (faceName.equals("y_min") && c1 == -0.5) return true;
            if (faceName.equals("y_max") && c1 == 0.5) return true;
            if (faceName.equals("z_min") && c2 == -0.5) return true;
            if (faceName.equals("z_max") && c2 == 0.5) return true;
        } else if (axis.equals("Y")) {
            if (faceName.equals("x_min") && c1 == -0.5) return true;
            if (faceName.equals("x_max") && c1 == 0.5) return true;
            if (faceName.equals("z_min") && c2 == -0.5) return true;
            if (faceName.equals("z_max") && c2 == 0.5) return true;
        } else if (axis.equals("Z")) {
            if (faceName.equals("x_min") && c1 == -0.5) return true;
            if (faceName.equals("x_max") && c1 == 0.5) return true;
            if (faceName.equals("y_min") && c2 == -0.5) return true;
            if (faceName.equals("y_max") && c2 == 0.5) return true;
        }
        return false;
    }

    // ─── 3D Plotting API implementations ─────────────────────────────────────

    public Line3D plot3D(double[] x, double[] y, double[] z) {
        return plot3D(x, y, z, null);
    }

    public Line3D plot3D(double[] x, double[] y, double[] z, String fmt) {
        Line3D line = new Line3D(x, y, z, fmt);
        addArtist(line);
        updateLimits3D(x, y, z);
        return line;
    }

    public Scatter3D scatter3D(double[] x, double[] y, double[] z) {
        Scatter3D scatter = new Scatter3D(x, y, z);
        addArtist(scatter);
        updateLimits3D(x, y, z);
        return scatter;
    }

    public Bar3D bar3D(double[] x, double[] y, double[] z, double[] dx, double[] dy, double[] dz) {
        Bar3D bar = new Bar3D(x, y, z, dx, dy, dz);
        addArtist(bar);
        for (int i = 0; i < x.length; i++) {
            updateLimits3D(new double[]{x[i], x[i] + dx[i]}, new double[]{y[i], y[i] + dy[i]}, new double[]{z[i], z[i] + dz[i]});
        }
        return bar;
    }

    public Surface3D plotSurface(double[][] X, double[][] Y, double[][] Z) {
        Surface3D surf = new Surface3D(X, Y, Z, false);
        addArtist(surf);
        updateLimits3D(X, Y, Z);
        return surf;
    }

    public Surface3D plotWireframe(double[][] X, double[][] Y, double[][] Z) {
        Surface3D surf = new Surface3D(X, Y, Z, true);
        addArtist(surf);
        updateLimits3D(X, Y, Z);
        return surf;
    }

    /**
     * Add a 3-D triangulated mesh. {@code vertices} is {@code (V, 3)},
     * {@code triangles} is {@code (T, 3)} of vertex indices. Depth-sorted
     * with the same painter's algorithm used by {@link Surface3D}. Suitable
     * for iso-surface visualisation, arbitrary triangle-soup input, or the
     * output of a Marching-Cubes / Marching-Tetrahedra extraction.
     */
    public TriMesh3D plotTriMesh(double[][] vertices, int[][] triangles) {
        TriMesh3D mesh = new TriMesh3D(vertices, triangles);
        addArtist(mesh);
        // Update axis limits from the vertex bounds.
        if (vertices.length > 0) {
            double xMin = Double.POSITIVE_INFINITY, xMax = Double.NEGATIVE_INFINITY;
            double yMin = Double.POSITIVE_INFINITY, yMax = Double.NEGATIVE_INFINITY;
            double zMin = Double.POSITIVE_INFINITY, zMax = Double.NEGATIVE_INFINITY;
            for (double[] v : vertices) {
                if (v[0] < xMin) xMin = v[0];
                if (v[0] > xMax) xMax = v[0];
                if (v[1] < yMin) yMin = v[1];
                if (v[1] > yMax) yMax = v[1];
                if (v[2] < zMin) zMin = v[2];
                if (v[2] > zMax) zMax = v[2];
            }
            double[][] X = {{xMin, xMax}};
            double[][] Y = {{yMin, yMax}};
            double[][] Z = {{zMin, zMax}};
            updateLimits3D(X, Y, Z);
        }
        return mesh;
    }

    public Voxel3D voxels(boolean[][][] filled) {
        double[] x = new double[filled.length + 1];
        double[] y = new double[filled[0].length + 1];
        double[] z = new double[filled[0][0].length + 1];
        for (int i = 0; i < x.length; i++) x[i] = i;
        for (int i = 0; i < y.length; i++) y[i] = i;
        for (int i = 0; i < z.length; i++) z[i] = i;
        return voxels(x, y, z, filled);
    }

    public Voxel3D voxels(double[] x, double[] y, double[] z, boolean[][][] filled) {
        Voxel3D vox = new Voxel3D(x, y, z, filled);
        addArtist(vox);
        updateLimits3D(vox.getXBounds(), vox.getYBounds(), vox.getZBounds());
        return vox;
    }

    public Text3D text3D(double x, double y, double z, String text) {
        Text3D textArtist = new Text3D(x, y, z, text);
        addArtist(textArtist);
        updateLimits3D(new double[]{x}, new double[]{y}, new double[]{z});
        return textArtist;
    }

    // ─── Overloads for Matplotlib API symmetry ────────────────────────────────

    public Line3D plot(double[] x, double[] y, double[] z) {
        return plot3D(x, y, z);
    }

    public Line3D plot(double[] x, double[] y, double[] z, String fmt) {
        return plot3D(x, y, z, fmt);
    }

    public Scatter3D scatter(double[] x, double[] y, double[] z) {
        return scatter3D(x, y, z);
    }

    public void text(double x, double y, double z, String text) {
        text3D(x, y, z, text);
    }

    // Eventual event/quiver/stem overloads
    public void stem(double[] x, double[] y, double[] z) {
        // Simplified stem implementation
        // Stem is a set of vertical lines from Z baseline (0) to Z coordinate, with a scatter point at the tip.
        double[] baseZ = new double[z.length];
        for (int i = 0; i < x.length; i++) {
            plot3D(new double[]{x[i], x[i]}, new double[]{y[i], y[i]}, new double[]{0, z[i]}, "b-");
        }
        scatter3D(x, y, z);
    }

    public void quiver(double[] x, double[] y, double[] z, double[] u, double[] v, double[] w) {
        // Quiver draws directional arrows at points (x, y, z) with components (u, v, w)
        for (int i = 0; i < x.length; i++) {
            double tx = x[i];
            double ty = y[i];
            double tz = z[i];
            double tu = u[i];
            double tv = v[i];
            double tw = w[i];
            // Line from (x, y, z) to (x + u, y + v, z + w)
            plot3D(new double[]{tx, tx + tu}, new double[]{ty, ty + tv}, new double[]{tz, tz + tw}, "r-");
            // Add a small arrowhead at the tip
            scatter3D(new double[]{tx + tu}, new double[]{ty + tv}, new double[]{tz + tw});
        }
    }
}
