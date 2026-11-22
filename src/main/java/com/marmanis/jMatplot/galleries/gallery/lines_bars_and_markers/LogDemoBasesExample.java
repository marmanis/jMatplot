package com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers;

import com.marmanis.jMatplot.core.Axes;
import com.marmanis.jMatplot.core.Bar;
import com.marmanis.jMatplot.core.Figure;
import java.awt.Color;

/**
 * jMatplot equivalent of the matplotlib example demonstrating logarithms with other bases.
 *
 * See https://matplotlib.org/stable/gallery/scales/log_demo.html
 */
public class LogDemoBasesExample {

    public static Figure createFigure() {
        Figure fig = new Figure();
        Axes ax = fig.addAxes();

        String[] categories = {"L1 cache", "L2 cache", "L3 cache", "RAM", "SSD"};
        double[] values = {32.0, 1000.0, 32000.0, 16000000.0, 512000000.0};

        Bar bar = ax.bar(categories, values);
        bar.setColor(new Color(0x1F, 0x77, 0xB4)); // default matplotlib blue

        ax.setYScale("log", 2.0);
        ax.setYLim(1.0, Math.pow(2.0, 31));
        ax.setYTicks(
            new double[]{1.0, Math.pow(2.0, 10), Math.pow(2.0, 20), Math.pow(2.0, 30)},
            new String[]{"kB", "MB", "GB", "TB"}
        );

        ax.setTitle("Typical memory sizes");
        ax.setShowGridY(true);
        ax.setShowGridX(false);

        return fig;
    }

    public static void main(String[] args) {
        createFigure().show();
    }
}
