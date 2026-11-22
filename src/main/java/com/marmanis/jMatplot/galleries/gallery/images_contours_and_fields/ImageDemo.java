package com.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import com.marmanis.jMatplot.core.Axes;
import com.marmanis.jMatplot.core.Figure;
import com.marmanis.jMatplot.core.Colormap;
import com.marmanis.jMatplot.core.LinearNorm;
import com.marmanis.jMatplot.galleries.GalleryExample;
import com.marmanis.jMatplot.style.StyleSheet;

/**
 * Many ways to plot images
 * <p>Matshow, imshow, and other image display methods.</p>
 * <p>Java equivalent of {@code galleries/gallery/images_contours_and_fields/image_demo.py}</p>
 *
 * @see com.marmanis.jMatplot.core.Axes
 * @see <a href="https://matplotlib.org/stable/gallery/images_contours_and_fields/image_demo.html">matplotlib: Many ways to plot images</a>
 */
public class ImageDemo implements GalleryExample {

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
        ax.imshow(data, Colormap.plasma(), new LinearNorm(min, max));
        ax.setTitle("Many ways to plot images (imshow)");
        ax.setXLabel("X coordinate");
        ax.setYLabel("Y coordinate");

        return fig;
    }

    /**
     * Stand-alone entry point.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Figure fig = new ImageDemo().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
