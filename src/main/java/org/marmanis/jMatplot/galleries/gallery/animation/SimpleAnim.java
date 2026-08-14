package org.marmanis.jMatplot.galleries.gallery.animation;

import org.marmanis.jMatplot.core.Animatable;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Line2D;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

/**
 * Circle expansion and contraction animation
 */
public class SimpleAnim implements GalleryExample, Animatable {

    private Line2D line;
    private final int numPoints = 100;
    private final double[] theta = new double[numPoints];

    public SimpleAnim() {
        for (int i = 0; i < numPoints; i++) {
            theta[i] = i * 2.0 * Math.PI / (numPoints - 1);
        }
    }

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        double R = 1.0;
        double[] x = new double[numPoints];
        double[] y = new double[numPoints];
        for (int i = 0; i < numPoints; i++) {
            x[i] = R * Math.cos(theta[i]);
            y[i] = R * Math.sin(theta[i]);
        }

        Figure fig = new Figure();
        fig.setAnimator(this);
        Axes ax = fig.addAxes();
        line = ax.plot(x, y);
        line.setColor(java.awt.Color.BLUE);
        line.setLineWidth(2.0f);

        ax.setXLim(-2.0, 2.0);
        ax.setYLim(-2.0, 2.0);
        ax.setTitle("Expanding and Contracting Circle");
        ax.setXLabel("x");
        ax.setYLabel("y");

        return fig;
    }

    public static void main(String[] args) {
        Figure fig = new SimpleAnim().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }

    @Override
    public int getFramesCount() {
        return 100;
    }

    @Override
    public int getFrameDelayMs() {
        return 40;
    }

    @Override
    public void updateFrame(int frameIndex, Figure fig) {
        if (line != null) {
            double t = frameIndex * 2.0 * Math.PI / getFramesCount();
            double R = 1.0 + 0.6 * Math.sin(t);
            double[] x = new double[numPoints];
            double[] y = new double[numPoints];
            for (int i = 0; i < numPoints; i++) {
                x[i] = R * Math.cos(theta[i]);
                y[i] = R * Math.sin(theta[i]);
            }
            line.setXData(x);
            line.setYData(y);
        }
    }
}
