package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.util.List;

/**
 * 3D Text Artist. Draws text at a 3D coordinate point.
 */
public class Text3D extends Artist implements Artist3D {

    private final double x;
    private final double y;
    private final double z;
    private final String text;

    private Color color = Color.BLACK;
    private String fontName = "SansSerif";
    private int fontSize = 10;

    public Text3D(double x, double y, double z, String text) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.text = text;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    public String getText() { return text; }

    public void setColor(Color color) { this.color = color; }
    public void setFontName(String fontName) { this.fontName = fontName; }
    public void setFontSize(int fontSize) { this.fontSize = fontSize; }

    @Override
    public void draw(Backend backend) {
        // Handled by parent Axes3D via collectPrimitives
    }

    @Override
    public void collectPrimitives(Axes3D ax, com.marmanis.jMatplot.backend.Backend backend, List<Primitive3D> list) {
        if (!isVisible() || text == null || text.isEmpty()) return;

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

        final Axes3D.Point3D pt = ax.project(x, y, z, xlMin, xlMax, ylMin, ylMax, zlMin, zlMax, vx, vy, vw, vh);

        list.add(new Primitive3D(pt.z) {
            @Override
            public void draw(Backend backend) {
                backend.drawScreenText(text, pt.x, pt.y, color, fontName, fontSize);
            }
        });
    }
}
