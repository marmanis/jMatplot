package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Pie;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * jMatplot equivalent of the matplotlib example: Pie Demo2
 */
public class PieDemo2 {

    public static Figure create() {
        Figure fig = new Figure();
        Axes[][] grid = fig.subplots(2, 2);

        double[] sizes = {15, 30, 45, 10};
        String[] labels = {"A", "B", "C", "D"};

        // Subplot 0,0: Basic
        Axes ax1 = grid[0][0];
        ax1.pie(sizes);
        ax1.setTitle("Basic Pie");

        // Subplot 0,1: Explode and Shadow
        Axes ax2 = grid[0][1];
        double[] explode = {0, 0.1, 0, 0};
        ax2.pie(sizes, explode, labels, null, null, true, 45);
        ax2.setTitle("Explode & Shadow");

        // Subplot 1,0: Autopct
        Axes ax3 = grid[1][0];
        ax3.pie(sizes, null, labels, null, "%1.0f%%", false, 0);
        ax3.setTitle("Autopct Labels");

        // Subplot 1,1: Donut style
        Axes ax4 = grid[1][1];
        Pie donut = ax4.pie(sizes);
        donut.setWedgeWidth(0.4);
        donut.setLabels(labels);
        ax4.setTitle("Donut Chart");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PieDemo2");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(720, 720);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
