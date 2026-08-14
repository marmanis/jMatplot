package com.marmanis.jMatplot.galleries.plot_types.arrays;

import com.marmanis.jMatplot.core.Axes;
import com.marmanis.jMatplot.core.Figure;
import com.marmanis.jMatplot.core.Colormap;
import com.marmanis.jMatplot.core.LinearNorm;
import com.marmanis.jMatplot.galleries.GalleryExample;
import com.marmanis.jMatplot.style.StyleSheet;

/**
 * imshow(Z)
 * <p>Display data as an image on a 2D regular raster.</p>
 * <p>Java equivalent of {@code galleries/plot_types/arrays/imshow.py}</p>
 *
 * @see com.marmanis.jMatplot.core.Axes
 */
public class ImshowPlot implements GalleryExample {

    /**
     * Create and return the Figure for this example.
     * @return the configured Figure ready to render
     */
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY_NO_GRID);

        // Make data representing a peaks function
        int rows = 120;
        int cols = 120;
        double[][] data = new double[rows][cols];
        double min = Double.MAX_VALUE;
        double max = -Double.MAX_VALUE;

        for (int i = 0; i < rows; i++) {
            double yVal = -3.0 + 6.0 * i / (rows - 1);
            for (int j = 0; j < cols; j++) {
                double xVal = -3.0 + 6.0 * j / (cols - 1);
                // Peaks function
                double val = 3 * Math.pow(1 - xVal, 2) * Math.exp(-(xVal * xVal) - (yVal + 1) * (yVal + 1))
                           - 10 * (xVal / 5 - Math.pow(xVal, 3) - Math.pow(yVal, 5)) * Math.exp(-xVal * xVal - yVal * yVal)
                           - 1.0 / 3 * Math.exp(-(xVal + 1) * (xVal + 1) - yVal * yVal);
                data[i][j] = val;
                if (val < min) min = val;
                if (val > max) max = val;
            }
        }

        Figure fig = new Figure();
        Axes ax = fig.addAxes();
        ax.imshow(data, Colormap.viridis(), new LinearNorm(min, max));
        ax.setTitle("imshow(Z) with Viridis Colormap");

        return fig;
    }

    /**
     * Stand-alone entry point.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Figure fig = new ImshowPlot().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
