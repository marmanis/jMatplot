package org.marmanis.jMatplot.galleries.gallery.animation;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Animatable;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Line3D;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

/**
 * 3D Helix Animation.
 * <p>Animates a drawing spiral/helix line moving up in 3D space.</p>
 */
public class HelixAnimation3D implements GalleryExample, Animatable {

    private Line3D line;
    private final int totalPoints = 120;

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        Figure fig = new Figure();
        fig.setAnimator(this);
        Axes3D ax = fig.addAxes3D();

        double[] x = new double[1];
        double[] y = new double[1];
        double[] z = new double[1];
        x[0] = 0.0;
        y[0] = 0.0;
        z[0] = 0.0;

        line = ax.plot3D(x, y, z);
        line.setColor(new java.awt.Color(220, 53, 69)); // Vibrant red
        line.setLineWidth(2.5f);

        ax.setXLim(-1.5, 1.5);
        ax.setYLim(-1.5, 1.5);
        ax.setZLim(0, 10);
        ax.setTitle("3D Helix Animation");

        return fig;
    }

    @Override
    public int getFramesCount() {
        return totalPoints;
    }

    @Override
    public int getFrameDelayMs() {
        return 40;
    }

    @Override
    public void updateFrame(int frameIndex, Figure fig) {
        if (line != null) {
            int len = frameIndex + 1;
            double[] x = new double[len];
            double[] y = new double[len];
            double[] z = new double[len];
            for (int i = 0; i < len; i++) {
                double theta = i * 0.25;
                x[i] = Math.cos(theta);
                y[i] = Math.sin(theta);
                z[i] = i * 10.0 / totalPoints;
            }
            line.setXData(x);
            line.setYData(y);
            line.setZData(z);
        }
    }
}
