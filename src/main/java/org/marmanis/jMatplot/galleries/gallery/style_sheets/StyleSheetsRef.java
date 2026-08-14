package org.marmanis.jMatplot.galleries.gallery.style_sheets;

import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

/**
 * Style sheets reference
 * <p>Compare all available style sheets.</p>
 * <p>Java equivalent of {@code galleries/gallery/style_sheets/style_sheets_reference.py}</p>
 *
 * @see Axes
 * @see <a href="https://matplotlib.org/stable/gallery/style_sheets/style_sheets_reference.html">matplotlib: Style sheets reference</a>
 */
public class StyleSheetsRef implements GalleryExample {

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
        ax.setTitle("Style sheets reference");
        ax.setXLabel("x");
        ax.setYLabel("y");

        return fig;
    }

    /**
     * Stand-alone entry point.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Figure fig = new StyleSheetsRef().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }
}
