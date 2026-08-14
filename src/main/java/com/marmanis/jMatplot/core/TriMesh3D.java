package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;

import java.awt.Color;
import java.awt.geom.Path2D;
import java.util.List;

/**
 * 3-D triangulated-mesh artist: a set of vertices plus a triangle index
 * list, rendered via the same painter's-algorithm depth-sorting that
 * {@link Surface3D} uses. Suitable for iso-surface visualisation of a
 * 3-D scalar field, arbitrary polygonal mesh input, or any application
 * that already has a triangle soup.
 *
 * <p>Data layout:
 * <ul>
 *   <li>{@code vertices} — {@code (V, 3)} array of world-space {@code (x, y, z)}.</li>
 *   <li>{@code triangles} — {@code (T, 3)} array of vertex indices; each
 *       row is one triangle. Vertex order controls the outward normal for
 *       diffuse shading — right-hand rule.</li>
 * </ul>
 *
 * <p>Adds one {@link Primitive3D} per triangle. For very large meshes
 * (say {@code T > 100k}) painter's-algorithm depth-sorting becomes the
 * bottleneck rather than the projection itself — that's a follow-up.
 */
public class TriMesh3D extends Artist implements Artist3D {

    private final double[][] vertices;
    private final int[][] triangles;

    private Color color = new Color(200, 100, 100);
    private Colormap colormap = null;
    private Color edgeColor = new Color(40, 40, 40, 90);
    private float edgeWidth = 0.5f;

    /** {@code vertices} is {@code (V, 3)}; {@code triangles} is {@code (T, 3)} of vertex indices. */
    public TriMesh3D(double[][] vertices, int[][] triangles) {
        if (vertices == null || triangles == null) {
            throw new IllegalArgumentException("vertices and triangles must be non-null");
        }
        for (double[] v : vertices) {
            if (v.length != 3) throw new IllegalArgumentException("each vertex must have 3 coords");
        }
        for (int[] t : triangles) {
            if (t.length != 3) throw new IllegalArgumentException("each triangle must reference 3 vertices");
            for (int idx : t) {
                if (idx < 0 || idx >= vertices.length) {
                    throw new IllegalArgumentException(
                        "triangle vertex index " + idx + " out of range [0, " + vertices.length + ")");
                }
            }
        }
        this.vertices = vertices;
        this.triangles = triangles;
    }

    public double[][] getVertices()  { return vertices; }
    public int[][]    getTriangles() { return triangles; }

    /** Solid fill colour when no colormap is set. */
    public void setColor(Color color) { this.color = color; }

    /** Optional colormap keyed by average triangle z (in world coordinates). */
    public void setColormap(Colormap colormap) { this.colormap = colormap; }

    public void setEdgeColor(Color edgeColor) { this.edgeColor = edgeColor; }
    public void setEdgeWidth(float edgeWidth) { this.edgeWidth = edgeWidth; }

    @Override
    public void draw(Backend backend) {
        // Handled by parent Axes3D via collectPrimitives.
    }

    @Override
    public void collectPrimitives(Axes3D ax, Backend backend, List<Primitive3D> list) {
        if (!isVisible() || triangles.length == 0) return;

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

        for (int[] tri : triangles) {
            double[] va = vertices[tri[0]];
            double[] vb = vertices[tri[1]];
            double[] vc = vertices[tri[2]];

            Axes3D.Point3D pa = ax.project(va[0], va[1], va[2],
                xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
            Axes3D.Point3D pb = ax.project(vb[0], vb[1], vb[2],
                xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);
            Axes3D.Point3D pc = ax.project(vc[0], vc[1], vc[2],
                xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

            double avgDepth = (pa.z + pb.z + pc.z) / 3.0;
            double avgZ = (va[2] + vb[2] + vc[2]) / 3.0;

            Color faceCol = color;
            if (colormap != null) {
                double normZ = (zlMax == zlMin) ? 0.5 : (avgZ - zlMin) / (zlMax - zlMin);
                faceCol = colormap.getColor(normZ);
            }

            double shadeFactor = 1.0;
            if (ax.isDiffuseShading()) {
                double ux = pb.rx - pa.rx;
                double uy = pb.ry - pa.ry;
                double uz = pb.rz - pa.rz;
                double wx = pc.rx - pa.rx;
                double wy = pc.ry - pa.ry;
                double wz = pc.rz - pa.rz;
                double nx = uy * wz - uz * wy;
                double ny = uz * wx - ux * wz;
                double nz = ux * wy - uy * wx;
                double len = Math.sqrt(nx * nx + ny * ny + nz * nz);
                if (len > 0) { nx /= len; ny /= len; nz /= len; }
                double dot = nx * (-0.485) + ny * 0.485 + nz * 0.728;
                double ambient = ax.getAmbientLight();
                shadeFactor = ambient + (1.0 - ambient) * Math.abs(dot);
            }

            final Color fillCol = new Color(
                clip((int) (faceCol.getRed()   * shadeFactor)),
                clip((int) (faceCol.getGreen() * shadeFactor)),
                clip((int) (faceCol.getBlue()  * shadeFactor)),
                faceCol.getAlpha());

            final Axes3D.Point3D fa = pa, fb = pb, fc = pc;
            list.add(new Primitive3D(avgDepth) {
                @Override
                public void draw(Backend backend) {
                    Path2D.Double path = new Path2D.Double();
                    path.moveTo(fa.x, fa.y);
                    path.lineTo(fb.x, fb.y);
                    path.lineTo(fc.x, fc.y);
                    path.closePath();
                    backend.drawScreenPath(path, edgeColor, fillCol, edgeWidth);
                }
            });
        }
    }

    private static int clip(int v) { return Math.max(0, Math.min(255, v)); }
}
