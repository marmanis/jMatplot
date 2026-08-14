package org.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

/**
 * Streamplots Demo
 * <p>Java equivalent of the first example from matplotlib's streamplot page.</p>
 */
public class Streamplots implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        // Make data
        double[] x = DataGenerator.linspace(-3.0, 3.0, 45);
        double[] y = DataGenerator.linspace(-3.0, 3.0, 45);
        double[][] U = new double[y.length][x.length];
        double[][] V = new double[y.length][x.length];
        double[][] speed = new double[y.length][x.length];
        double speedMax = 0.0;

        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                double X = x[j];
                double Y = y[i];
                U[i][j] = -1.0 - X*X + Y;
                V[i][j] = 1.0 + X - Y*Y;
                speed[i][j] = Math.sqrt(U[i][j]*U[i][j] + V[i][j]*V[i][j]);
                if (speed[i][j] > speedMax) {
                    speedMax = speed[i][j];
                }
            }
        }
        if (speedMax == 0.0) speedMax = 1.0;

        Figure fig = new Figure();
        Axes[][] axs = fig.subplots(4, 2);

        // 1. Varying density along a streamline
        Axes ax0 = axs[0][0];
        StreamplotArtist s0 = ax0.streamplot(x, y, U, V);
        s0.setDensity(0.5, 1.0);
        s0.setColor(new Color(0, 100, 200));
        ax0.setTitle("Varying Density");

        // 2. Varying color along a streamline
        Axes ax1 = axs[0][1];
        StreamplotArtist s1 = ax1.streamplot(x, y, U, V);
        s1.setColorGrid(U);
        s1.setLineWidth(2.0f);
        s1.setColormap(Colormap.plasma());
        ax1.setTitle("Varying Color");

        // 3. Varying line width along a streamline
        Axes ax2 = axs[1][0];
        double[][] W = new double[y.length][x.length];
        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                W[i][j] = 4.0 * speed[i][j] / speedMax + 0.5;
            }
        }
        StreamplotArtist s2 = ax2.streamplot(x, y, U, V);
        s2.setLineWidths(W);
        s2.setColor(Color.DARK_GRAY);
        s2.setDensity(0.6, 0.6);
        s2.setNumArrows(5);
        ax2.setTitle("Varying Line Width");

        // 4. Controlling starting points
        Axes ax3 = axs[1][1];
        double[][] seeds = new double[][]{
            {-2, -2}, {-1, -1}, {0, 0}, {1, 1}, {2, 2}, {-1, 2}
        };
        StreamplotArtist s3 = ax3.streamplot(x, y, U, V);
        s3.setStartPoints(seeds);
        s3.setColorGrid(U);
        s3.setColormap(Colormap.viridis());
        s3.setLineWidth(2.0f);
        ax3.setTitle("Controlling Starting Points");

        Scatter sc = ax3.scatter(new double[]{-2, -1, 0, 1, 2, -1}, new double[]{-2, -1, 0, 1, 2, 2});
        sc.setColor(Color.BLUE);
        sc.setMarker("o");
        sc.setMarkerSize(8.0f);

        // 5. Multiple arrows
        Axes ax4 = axs[2][0];
        StreamplotArtist s4 = ax4.streamplot(x, y, U, V);
        s4.setNumArrows(3);
        ax4.setTitle("Multiple arrows");

        // 6. Blank placeholder (axis off in original)
        Axes ax5 = axs[2][1];
        ax5.setTitle("Empty Axes");

        // 7. Streamplot with Masking
        Axes ax6 = axs[3][0];
        double[][] U_masked = new double[y.length][x.length];
        for (int i = 0; i < y.length; i++) {
            for (int j = 0; j < x.length; j++) {
                boolean masked = (i >= y.length * 0.4 && i <= y.length * 0.6 && j >= x.length * 0.4 && j <= x.length * 0.6);
                boolean nan = (i < y.length * 0.2 && j < x.length * 0.2);
                if (masked || nan) {
                    U_masked[i][j] = Double.NaN;
                } else {
                    U_masked[i][j] = U[i][j];
                }
            }
        }
        StreamplotArtist s6 = ax6.streamplot(x, y, U_masked, V);
        s6.setColor(Color.RED);
        ax6.setTitle("Streamplot with Masking");

        // 8. Streamplot with unbroken streamlines
        Axes ax7 = axs[3][1];
        StreamplotArtist s7 = ax7.streamplot(x, y, U, V);
        s7.setBrokenStreamlines(false);
        s7.setColor(Color.BLACK);
        ax7.setTitle("Streamplot with unbroken streamlines");

        return fig;
    }

    public static void main(String[] args) {
        Figure fig = new Streamplots().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
