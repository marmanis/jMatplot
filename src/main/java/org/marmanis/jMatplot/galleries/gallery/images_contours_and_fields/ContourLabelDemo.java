package org.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.ContourArtist;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

/**
 * Contour Label Demo
 * <p>Java equivalent of {@code galleries/gallery/images_contours_and_fields/contour_label_demo.py}</p>
 */
public class ContourLabelDemo implements GalleryExample {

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

        Figure fig = new Figure();
        Axes[][] axs = fig.subplots(1, 2);

        // Left subplot: label only a subset of levels
        Axes ax1 = axs[0][0];
        double[] levels1 = new double[]{-1.5, -1.0, -0.5, 0.5, 1.0, 1.5};
        ContourArtist c1 = ax1.contour(X, Y, Z, levels1);
        c1.setColor(Color.BLUE);
        c1.clabel(true, 10);
        ax1.setTitle("Label subset of levels");

        // Right subplot: custom line width and level labels
        Axes ax2 = axs[0][1];
        double[] levels2 = new double[]{-2.0, 0.0, 2.0};
        ContourArtist c2 = ax2.contour(X, Y, Z, levels2);
        c2.setColor(Color.RED);
        c2.setLineWidth(3.0f);
        c2.clabel(true, 12);
        ax2.setTitle("Thicker lines & custom size");

        return fig;
    }

    public static void main(String[] args) {
        Figure fig = new ContourLabelDemo().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
