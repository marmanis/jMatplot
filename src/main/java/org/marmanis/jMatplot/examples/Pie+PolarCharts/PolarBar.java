package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.core.PolarAxes;

import java.awt.Color;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * jMatplot equivalent of the matplotlib example: Bar chart on polar axis
 */
public class PolarBar {

    public static Figure create() {
        Figure fig = new Figure();
        PolarAxes ax = fig.addPolarAxes();

        int n = 20;
        double[] theta = new double[n];
        double[] radii = new double[n];
        Color[] colors = new Color[n];

        Random rng = new Random(42);
        for (int i = 0; i < n; i++) {
            theta[i] = (i / (double) n) * 2.0 * Math.PI;
            radii[i] = 2.0 + rng.nextDouble() * 8.0;
            float hue = (float) (radii[i] / 10.0);
            colors[i] = Color.getHSBColor(hue, 0.7f, 0.9f);
        }

        double width = (2.0 * Math.PI / n) * 0.8;
        ax.bar(theta, radii, width, 0.0, colors, 0.6f);
        ax.setRMax(10.0);
        ax.setRTicks(new double[]{2.0, 4.0, 6.0, 8.0, 10.0});
        ax.setTitle("Bar chart on polar axis");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PolarBar");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
