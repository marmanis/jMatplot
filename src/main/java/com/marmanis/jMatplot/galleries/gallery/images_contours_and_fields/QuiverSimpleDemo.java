package com.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import com.marmanis.jMatplot.core.Axes;
import com.marmanis.jMatplot.core.Figure;
import com.marmanis.jMatplot.data.DataGenerator;
import com.marmanis.jMatplot.galleries.GalleryExample;
import com.marmanis.jMatplot.style.StyleSheet;

/**
 * Quiver Simple Demo
 * <p>A simple quiver plot.</p>
 * <p>Java equivalent of {@code galleries/gallery/images_contours_and_fields/quiver_simple_demo.py}</p>
 */
public class QuiverSimpleDemo implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        // Make data
        double[] x = DataGenerator.arange(0, 2 * Math.PI, 0.2);
        double[] y = DataGenerator.arange(0, 2 * Math.PI, 0.2);
        double[][] X = new double[y.length][x.length];
        double[][] Y = new double[y.length][x.length];
        double[][] U = new double[y.length][x.length];
        double[][] V = new double[y.length][x.length];
        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                X[i][j] = x[j];
                Y[i][j] = y[i];
                U[i][j] = Math.cos(x[j]) * 0.15;
                V[i][j] = Math.sin(y[i]) * 0.15;
            }
        }

        // Plot
        Figure fig = new Figure();
        Axes ax = fig.addAxes();
        ax.quiver(X, Y, U, V);
        ax.setTitle("Quiver Simple Demo");
        ax.setXLabel("x");
        ax.setYLabel("y");

        return fig;
    }

    public static void main(String[] args) {
        Figure fig = new QuiverSimpleDemo().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
