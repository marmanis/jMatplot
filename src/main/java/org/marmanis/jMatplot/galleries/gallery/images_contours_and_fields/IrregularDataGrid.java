package org.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Colormap;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.TriContourArtist;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

/**
 * Irregular Data Grid Demo
 * <p>Java equivalent of {@code galleries/gallery/images_contours_and_fields/irregulardatagrid.py}</p>
 */
public class IrregularDataGrid implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        // Generate 200 irregular points
        java.util.Random rand = new java.util.Random(12345);
        double[] x = new double[200];
        double[] y = new double[200];
        double[] z = new double[200];
        for (int i = 0; i < 200; i++) {
            x[i] = rand.nextDouble() * 4.0 - 2.0;
            y[i] = rand.nextDouble() * 4.0 - 2.0;
            z[i] = x[i] * Math.exp(-x[i]*x[i] - y[i]*y[i]);
        }

        Figure fig = new Figure();
        Axes[][] axs = fig.subplots(1, 2);

        // Left subplot: tricontour (unstructured contour lines)
        Axes ax1 = axs[0][0];
        double[] levels = new double[]{-0.4, -0.3, -0.2, -0.1, 0.0, 0.1, 0.2, 0.3, 0.4};
        TriContourArtist tc1 = ax1.tricontour(x, y, z, levels);
        tc1.setColor(Color.BLACK);
        ax1.setTitle("Tricontour (lines)");

        // Right subplot: tricontourf (unstructured filled contours)
        Axes ax2 = axs[0][1];
        TriContourArtist tc2 = ax2.tricontourf(x, y, z, levels);
        tc2.setColormap(Colormap.viridis());
        ax2.setTitle("Tricontourf (filled)");

        return fig;
    }

    public static void main(String[] args) {
        Figure fig = new IrregularDataGrid().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
