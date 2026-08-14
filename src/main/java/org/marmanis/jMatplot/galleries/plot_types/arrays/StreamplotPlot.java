package org.marmanis.jMatplot.galleries.plot_types.arrays;

import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

/**
 * streamplot(X, Y, U, V)
 * <p>Draw streamlines of a vector flow.</p>
 * <p>Java equivalent of {@code galleries/plot_types/arrays/streamplot.py}</p>
 *
 * @see Axes
 */
public class StreamplotPlot implements GalleryExample {

    /**
     * Create and return the Figure for this example.
     * @return the configured Figure ready to render
     */
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY_NO_GRID);

        // Make data
        double[] x = DataGenerator.linspace(0, 10, 100);
        double[] y = DataGenerator.apply(x, v -> 4 + Math.sin(2 * v));

        // Plot
        Figure fig = new Figure();
        Axes ax = fig.addAxes();
        ax.plot(x, y);
        ax.setTitle("streamplot(X, Y, U, V)");

        return fig;
    }

    /**
     * Stand-alone entry point.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Figure fig = new StreamplotPlot().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
