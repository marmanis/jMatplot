package org.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Colormap;
import org.marmanis.jMatplot.core.ContourArtist;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

/**
 * Contour Demo
 * <p>Java equivalent of {@code galleries/gallery/images_contours_and_fields/contour_demo.py}</p>
 */
public class ContourDemo implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        // Make data
        double[] x = DataGenerator.linspace(-3.0, 3.0, 50);
        double[] y = DataGenerator.linspace(-2.0, 2.0, 50);
        double[][] X = new double[y.length][x.length];
        double[][] Y = new double[y.length][x.length];
        double[][] Z = new double[y.length][x.length];
        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                X[i][j] = x[j];
                Y[i][j] = y[i];
                double z1 = Math.exp(-x[j]*x[j] - y[i]*y[i]);
                double z2 = Math.exp(-(x[j]-1)*(x[j]-1) - (y[i]-1)*(y[i]-1));
                Z[i][j] = (z1 - z2) * 2.0;
            }
        }

        double[] levels = new double[]{-2.0, -1.5, -1.0, -0.5, 0.0, 0.5, 1.0, 1.5, 2.0};

        Figure fig = new Figure();
        Axes[][] axs = fig.subplots(2, 2);

        // 1. Simplest default with labels
        Axes ax1 = axs[0][0];
        ContourArtist c1 = ax1.contour(X, Y, Z, levels);
        c1.clabel(true, 9);
        ax1.setTitle("Simplest default with labels");

        // 2. Filled contours
        Axes ax2 = axs[0][1];
        ax2.contourf(X, Y, Z, levels);
        ax2.setTitle("Filled contours (contourf)");

        // 3. Contour lines with a single color
        Axes ax3 = axs[1][0];
        ContourArtist c3 = ax3.contour(X, Y, Z, levels);
        c3.setColor(Color.BLACK);
        c3.clabel(true, 9);
        ax3.setTitle("Single color (black) lines");

        // 4. Filled contours with different colormap
        Axes ax4 = axs[1][1];
        ContourArtist c4 = ax4.contourf(X, Y, Z, levels);
        c4.setColormap(Colormap.plasma());
        ax4.setTitle("Filled contours (plasma cmap)");

        return fig;
    }

    public static void main(String[] args) {
        Figure fig = new ContourDemo().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
