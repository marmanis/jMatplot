package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * jMatplot equivalent of the matplotlib example: Pie charts
 */
public class PieFeatures {

    public static Figure create() {
        Figure fig = new Figure();
        Axes ax = fig.addAxes();

        double[] sizes = {15, 30, 45, 10};
        String[] labels = {"Frogs", "Hogs", "Dogs", "Logs"};
        double[] explode = {0, 0.1, 0, 0};
        Color[] colors = {
            new Color(0xff, 0x99, 0x99),
            new Color(0x66, 0xb3, 0xff),
            new Color(0x99, 0xff, 0x99),
            new Color(0xff, 0xcc, 0x99)
        };

        ax.pie(sizes, explode, labels, colors, "%1.1f%%", true, 90);
        ax.setTitle("Pie charts");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PieFeatures");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
