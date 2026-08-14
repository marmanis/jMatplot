package org.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Colormap;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.QuiverArtist;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

/**
 * Advanced quiver and quiverkey
 * <p>Java equivalent of {@code galleries/gallery/images_contours_and_fields/quiver_demo.py} demonstrating the three figures.</p>
 */
public class QuiverDemo implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        // Make data
        double[] x = DataGenerator.arange(-2.0, 2.01, 0.2);
        double[] y = DataGenerator.arange(-2.0, 2.01, 0.2);
        double[][] X = new double[y.length][x.length];
        double[][] Y = new double[y.length][x.length];
        double[][] U = new double[y.length][x.length];
        double[][] V = new double[y.length][x.length];
        double[][] M = new double[y.length][x.length]; // Magnitude for coloring
        double[][] A = new double[y.length][x.length]; // Angle for coloring
        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                X[i][j] = x[j];
                Y[i][j] = y[i];
                U[i][j] = Math.cos(x[j]) * y[i] * 0.12;
                V[i][j] = Math.sin(y[i]) * x[j] * 0.12;
                M[i][j] = Math.sqrt(U[i][j]*U[i][j] + V[i][j]*V[i][j]);
                A[i][j] = Math.atan2(V[i][j], U[i][j]);
            }
        }

        Figure fig = new Figure();
        Axes[][] axs = fig.subplots(1, 3);

        // 1. Colored by magnitude, pivot mid
        Axes ax1 = axs[0][0];
        QuiverArtist q1 = ax1.quiver(X, Y, U, V, M);
        q1.setColormap(Colormap.viridis());
        q1.setPivot("mid");
        ax1.setTitle("Mid pivot / Speed Color");

        // 2. Colored by angle, pivot mid, custom linewidth
        Axes ax2 = axs[0][1];
        QuiverArtist q2 = ax2.quiver(X, Y, U, V, A);
        q2.setColormap(Colormap.plasma());
        q2.setPivot("mid");
        q2.setLineWidth(1.5f);
        ax2.setTitle("Mid pivot / Angle Color");

        // 3. Single color (red), pivot tail
        Axes ax3 = axs[0][2];
        QuiverArtist q3 = ax3.quiver(X, Y, U, V);
        q3.setColor(Color.RED);
        q3.setPivot("tail");
        ax3.setTitle("Tail pivot / Red Color");

        return fig;
    }

    public static void main(String[] args) {
        Figure fig = new QuiverDemo().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
