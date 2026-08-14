package org.marmanis.jMatplot.galleries.gallery.animation;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Animatable;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Surface3D;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

/**
 * 3D Pond Ripple Animation.
 * <p>Animates a radiating wave ripple in 3D using a wireframe surface plot.</p>
 */
public class PondRipple3D implements GalleryExample, Animatable {

    private Surface3D surface;
    private final int n = 30;

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        Figure fig = new Figure();
        fig.setAnimator(this);
        Axes3D ax = fig.addAxes3D();

        double[][] X = new double[n][n];
        double[][] Y = new double[n][n];
        double[][] Z = computeRipple(0);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                X[i][j] = -5.0 + 10.0 * i / (n - 1);
                Y[i][j] = -5.0 + 10.0 * j / (n - 1);
            }
        }

        surface = ax.plotWireframe(X, Y, Z);
        surface.setColor(new java.awt.Color(0, 114, 189));

        ax.setXLim(-5, 5);
        ax.setYLim(-5, 5);
        ax.setZLim(-1.0, 1.0);
        ax.setTitle("3D Pond Ripple Animation");

        return fig;
    }

    private double[][] computeRipple(int frame) {
        double[][] Z = new double[n][n];
        double t = frame * 0.15;
        for (int i = 0; i < n; i++) {
            double x = -5.0 + 10.0 * i / (n - 1);
            for (int j = 0; j < n; j++) {
                double y = -5.0 + 10.0 * j / (n - 1);
                double r = Math.sqrt(x * x + y * y) + 1e-9;
                Z[i][j] = Math.sin(r - t) / r;
            }
        }
        return Z;
    }

    @Override
    public int getFramesCount() {
        return 100;
    }

    @Override
    public int getFrameDelayMs() {
        return 50;
    }

    @Override
    public void updateFrame(int frameIndex, Figure fig) {
        if (surface != null) {
            surface.setZData(computeRipple(frameIndex));
        }
    }
}
