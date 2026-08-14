package org.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Line2D;
import org.marmanis.jMatplot.core.StreamplotArtist;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

/**
 * Streamline Computation
 * <p>Java equivalent of the second example from matplotlib's streamplot page.</p>
 */
public class StreamlineComputation implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        // Make data
        int n = 50;
        double[] x = DataGenerator.linspace(-2.0, 2.0, n);
        double[] y = DataGenerator.linspace(-3.0, 3.0, n);
        double[][] VX = new double[y.length][x.length];
        double[][] VY = new double[y.length][x.length];

        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                double xi = x[j];
                double yj = y[i];
                double r = Math.sqrt(xi*xi + yj*yj);
                if (r < 1.0) {
                    VX[i][j] = Double.NaN;
                    VY[i][j] = Double.NaN;
                } else {
                    double th = Math.atan2(yj, xi);
                    double vr = -Math.cos(th) / (r * r);
                    double vt = -Math.sin(th) / (r * r) - 1.0 / r;
                    VX[i][j] = vr * Math.cos(th) - vt * Math.sin(th) + 1.0;
                    VY[i][j] = vr * Math.sin(th) + vt * Math.cos(th);
                }
            }
        }

        // Seed points
        int nSeed = 40;
        double[][] seedPts = new double[nSeed][2];
        for (int i = 0; i < nSeed; i++) {
            seedPts[i][0] = -1.75;
            seedPts[i][1] = -2.0 + 4.0 * i / (nSeed - 1);
        }

        // Cylinder outline data
        double[] cx = new double[100];
        double[] cy = new double[100];
        for (int i = 0; i < 100; i++) {
            double a = i * 2.0 * Math.PI / 99.0;
            cx[i] = Math.cos(a);
            cy[i] = Math.sin(a);
        }

        Figure fig = new Figure();
        Axes[][] axs = fig.subplots(3, 1);

        double[] maxVals = new double[]{0.05, 1.0, 5.0};

        for (int row = 0; row < 3; row++) {
            double maxVal = maxVals[row];
            Axes ax = axs[row][0];

            // 1. Plot main streamlines
            StreamplotArtist s = ax.streamplot(x, y, VX, VY);
            s.setStartPoints(seedPts);
            s.setBrokenStreamlines(false);
            s.setColor(Color.BLACK);
            s.setLineWidth(0.6f);
            s.setStepSizeScale(maxVal);
            s.setNumArrows(0); // disable arrows for clean visualization

            // Draw main cylinder
            Line2D circ = ax.plot(cx, cy);
            circ.setColor(Color.BLACK);
            circ.setLineWidth(2.0f);

            // 2. Add zoomed inset axes
            java.awt.geom.Rectangle2D parentPos = ax.getPosition();
            double px = parentPos.getX();
            double py = parentPos.getY();
            double pw = parentPos.getWidth();
            double ph = parentPos.getHeight();

            double insX = px + pw * 0.05;
            double insY = py + ph * 0.6;
            double insW = pw * 0.28;
            double insH = ph * 0.35;

            Axes axIns = fig.addAxes(insX, insY, insW, insH);
            StreamplotArtist sIns = axIns.streamplot(x, y, VX, VY);
            sIns.setStartPoints(seedPts);
            sIns.setBrokenStreamlines(false);
            sIns.setColor(Color.BLACK);
            sIns.setLineWidth(2.0f);
            sIns.setStepSizeScale(maxVal);
            sIns.setNumArrows(0);

            // Draw inset cylinder
            Line2D circIns = axIns.plot(cx, cy);
            circIns.setColor(Color.BLACK);
            circIns.setLineWidth(5.0f);

            axIns.setXLim(-1.2, -0.7);
            axIns.setYLim(-0.8, -0.4);

            // Draw zoomed rectangle box on the main axes
            Line2D zoomBox = ax.plot(
                new double[]{-1.2, -0.7, -0.7, -1.2, -1.2},
                new double[]{-0.8, -0.8, -0.4, -0.4, -0.8}
            );
            zoomBox.setColor(Color.RED);
            zoomBox.setLineWidth(1.0f);

            ax.setYLim(-1.5, 1.5);
            ax.setTitle("integration_max_step_scale: " + maxVal + (maxVal == 1.0 ? " (default)" : ""));
        }

        return fig;
    }

    public static void main(String[] args) {
        Figure fig = new StreamlineComputation().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
