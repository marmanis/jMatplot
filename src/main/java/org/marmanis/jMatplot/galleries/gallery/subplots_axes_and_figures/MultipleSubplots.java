package org.marmanis.jMatplot.galleries.gallery.subplots_axes_and_figures;

import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

/**
 * Multiple subplots
 * <p>Use multiple columns/rows of subplots.</p>
 * <p>Java equivalent of {@code galleries/gallery/subplots_axes_and_figures/subplot.py}</p>
 *
 * @see Axes
 * @see <a href="https://matplotlib.org/stable/gallery/subplots_axes_and_figures/subplot.html">matplotlib: Multiple subplots</a>
 */
public class MultipleSubplots implements GalleryExample {

    /**
     * Create and return the Figure for this example.
     * @return the configured Figure ready to render
     */
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        // Make data
        double[] x = DataGenerator.linspace(0, 10, 50);
        double[] y = DataGenerator.apply(x, v -> Math.sin(v));

        // Plot
        Figure fig = new Figure();
        Axes ax = fig.addAxes();
        ax.plot(x, y);
        ax.setTitle("Multiple subplots");
        ax.setXLabel("x");
        ax.setYLabel("y");

        return fig;
    }

    /**
     * Stand-alone entry point.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Figure fig = new MultipleSubplots().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
