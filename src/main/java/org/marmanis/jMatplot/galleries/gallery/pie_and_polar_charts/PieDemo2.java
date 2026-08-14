package org.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Pie;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class PieDemo2 implements GalleryExample {

    /**
     * Create and return the Figure for this example.
     * @return the configured Figure ready to render
     */
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes[][] grid = fig.subplots(2, 2);

        double[] sizes = {15, 30, 45, 10};
        String[] labels = {"A", "B", "C", "D"};

        Axes ax1 = grid[0][0];
        ax1.pie(sizes);
        ax1.setTitle("Basic Pie");

        Axes ax2 = grid[0][1];
        double[] explode = {0, 0.1, 0, 0};
        ax2.pie(sizes, explode, labels, null, null, true, 45);
        ax2.setTitle("Explode & Shadow");

        Axes ax3 = grid[1][0];
        ax3.pie(sizes, null, labels, null, "%1.0f%%", false, 0);
        ax3.setTitle("Autopct Labels");

        Axes ax4 = grid[1][1];
        Pie donut = ax4.pie(sizes);
        donut.setWedgeWidth(0.4);
        donut.setLabels(labels);
        ax4.setTitle("Donut Chart");

        return fig;
    }
}
