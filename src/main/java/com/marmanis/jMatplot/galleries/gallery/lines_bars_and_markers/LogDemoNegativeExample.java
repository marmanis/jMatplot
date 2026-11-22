package com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers;

import com.marmanis.jMatplot.core.Axes;
import com.marmanis.jMatplot.core.Figure;
import com.marmanis.jMatplot.core.Errorbar;
import com.marmanis.jMatplot.data.DataGenerator;
import java.awt.Color;

/**
 * jMatplot equivalent of the matplotlib example showing how standard log scales
 * handle zero and negative values by masking or clipping them.
 *
 * See https://matplotlib.org/stable/gallery/scales/log_demo.html
 */
public class LogDemoNegativeExample {

    public static Figure createFigure() {
        double[] x = DataGenerator.linspace(0.0, 2.0, 10);
        double[] y = DataGenerator.apply(x, val -> Math.pow(10.0, val));
        double[] yerr = DataGenerator.apply(y, val -> 1.75 + 0.75 * val);

        Figure fig = new Figure();
        fig.suptitle("errorbars going negative");

        Axes[][] grid = fig.subplots(1, 2);

        // ax1: nonpositive="mask"
        Axes ax1 = grid[0][0];
        ax1.setYScale("log", "mask");
        ax1.setTitle("nonpositive=\"mask\"");
        Errorbar eb1 = ax1.errorbar(x, y, yerr, "o", 5.0f);
        eb1.setColor(new Color(0x1F, 0x77, 0xB4)); // default matplotlib blue

        // ax2: nonpositive="clip"
        Axes ax2 = grid[0][1];
        ax2.setYScale("log", "clip");
        ax2.setTitle("nonpositive=\"clip\"");
        Errorbar eb2 = ax2.errorbar(x, y, yerr, "o", 5.0f);
        eb2.setColor(new Color(0x1F, 0x77, 0xB4));

        return fig;
    }

    public static void main(String[] args) {
        createFigure().show();
    }
}
