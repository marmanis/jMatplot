package org.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers;

import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Line2D;
import org.marmanis.jMatplot.data.DataGenerator;
import java.awt.Color;

/**
 * jMatplot equivalent of the matplotlib example demonstrating convenience
 * functions semilogx, semilogy, and loglog.
 *
 * See https://matplotlib.org/stable/gallery/scales/log_demo.html
 */
public class LogDemoConvenienceExample {

    public static Figure createFigure() {
        Figure fig = new Figure();
        Axes[][] grid = fig.subplots(1, 3);

        // ax1: semilogx
        Axes ax1 = grid[0][0];
        double[] t = DataGenerator.arange(0.01, 10.0, 0.01);
        double[] y1 = DataGenerator.apply(t, val -> Math.sin(2.0 * Math.PI * val));
        Line2D line1 = ax1.semilogx(t, y1);
        line1.setColor(new Color(0x1F, 0x77, 0xB4)); // default matplotlib blue
        ax1.setTitle("semilogx");
        ax1.setShowGridX(true);
        ax1.setShowGridY(true);
        ax1.setShowMinorGridX(true);
        ax1.setShowMinorGridY(true);

        // ax2: semilogy
        Axes ax2 = grid[0][1];
        double[] x2 = {0.0, 4.0, 8.0, 12.0};
        double[] y2 = {1.0, 10.0, 100.0, 1000.0};
        Line2D line2 = ax2.semilogy(x2, y2);
        line2.setColor(new Color(0x1F, 0x77, 0xB4));
        line2.setMarker("o");
        line2.setMarkerSize(6.0f);
        line2.setDashPattern(new float[]{6.0f, 6.0f});
        ax2.setTitle("semilogy");
        ax2.setShowGridX(true);
        ax2.setShowGridY(true);
        ax2.setShowMinorGridX(true);
        ax2.setShowMinorGridY(true);

        // ax3: loglog
        Axes ax3 = grid[0][2];
        double[] x3 = {1.0, 10.0, 100.0, 1000.0};
        double[] y3 = {5.0, 50.0, 500.0, 5000.0};
        Line2D line3 = ax3.loglog(x3, y3);
        line3.setColor(new Color(0x1F, 0x77, 0xB4));
        line3.setMarker("o");
        line3.setMarkerSize(6.0f);
        line3.setDashPattern(new float[]{6.0f, 6.0f});
        ax3.setTitle("loglog");
        ax3.setShowGridX(true);
        ax3.setShowGridY(true);
        ax3.setShowMinorGridX(true);
        ax3.setShowMinorGridY(true);

        return fig;
    }

    public static void main(String[] args) {
        createFigure().show();
    }
}
